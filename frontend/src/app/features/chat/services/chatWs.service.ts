import { Injectable } from '@angular/core';
import { Client, IMessage, StompSubscription } from '@stomp/stompjs';
import { BehaviorSubject, Observable } from 'rxjs';
import { ChatMessage } from '../interfaces/chat.interface';

@Injectable({ providedIn: 'root' })
export class ChatWsService {

  private client: Client | null = null;
  private subscription: StompSubscription | null = null;

  private messageSubject = new BehaviorSubject<ChatMessage[]>([]);
  public messages$: Observable<ChatMessage[]> = this.messageSubject.asObservable();

  public connect(): void {
    if (this.client?.connected) {
      return;
    }

    this.client = new Client({
      brokerURL: 'ws://localhost:8080/ws',
      onConnect: () => {
        console.log('Websocket connecté');
      },
      onStompError: (frame) => {
        console.error('Erreur du broker: ' + frame.headers['message']);
        console.error('Détails supplémentaires: ' + frame.body);
      },
    });

    this.client.activate();
  }

  public subscribeToSession(sessionId: number, historique: ChatMessage[]): void {
    if (!this.client?.connected) {
      console.error('Websocket non connecté');
      return;
    }

    this.subscription?.unsubscribe();
    this.messageSubject.next(historique);

    this.subscription = this.client.subscribe(`/topic/chat/${sessionId}`, (frame: IMessage) => {
      const chatMessage: ChatMessage = JSON.parse(frame.body);
      this.messageSubject.next([...this.messageSubject.value, chatMessage]);
    });
  }

  public sendMessage(sessionId: number, content: string, sender: string): void {
    if (!this.client?.connected) {
      console.error('Websocket non connecté');
      return;
    }
    this.client.publish({
      destination: `/app/chat/${sessionId}`,
      body: JSON.stringify({ content, sender }),
    });
  }

  public disconnect(): void {
    this.subscription?.unsubscribe();
    this.client?.deactivate();
  }

}
