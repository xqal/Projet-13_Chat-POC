import { Component, inject } from '@angular/core';
import { AsyncPipe } from '@angular/common';
import { Observable, of } from 'rxjs';

import { ChatRestService } from '../services/chatRest.service';
import { ChatWsService } from '../services/chatWs.service';
import { ChatSession, ChatMessage, CreateSessionRequest } from '../interfaces/chat.interface';
import { User } from '../../../interfaces/user.interface';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-chat',
  standalone: true,
  imports: [AsyncPipe, FormsModule],
  templateUrl: './chat.component.html',
  styleUrl: './chat.component.scss',
})

export class ChatComponent {
  private chatRestService = inject(ChatRestService);
  private chatWsService = inject(ChatWsService);

  users: User[] = [
    { username: 'Client 1', role: 'CLIENT' },
    { username: 'Client 2', role: 'CLIENT' },
    { username: 'Support', role: 'SUPPORT' }
  ];

  currentUser: User | null = null;
  currentSession: ChatSession | null = null;

  sessions$: Observable<ChatSession[]> = of([]);
  messages$: Observable<ChatMessage[]> = this.chatWsService.messages$;

  messageContent: string = '';

  public selectUser(user: User) {
    this.currentUser = user;
    this.chatWsService.connect();
    this.loadSessions();
  }

  public selectSession(session: ChatSession) {
    this.currentSession = session;
    this.chatRestService.getMessagesBySessionId(session.id).subscribe({
      next: (historique: ChatMessage[]) => {
        this.chatWsService.subscribeToSession(session.id, historique);
      },
      error: (error: any) => {
        console.error(error);
      }
    });
  }

  public loadSessions() {
    const user = this.currentUser;

    if (!user) {
      return;
    }

    if (user.role === 'CLIENT') {
      this.sessions$ = this.chatRestService.getSessionsByUserId(user.username);
    } else {
      this.sessions$ = this.chatRestService.getAllSessions();
    }
  }

  public createSession() {
    if (!this.currentUser || this.currentUser.role !== 'CLIENT') {
      return;
    }
    const request: CreateSessionRequest = {userId: this.currentUser.username};

    this.chatRestService.createSession(request).subscribe({
      next: (response: ChatSession) => {
        this.currentSession = response;
        this.loadSessions();
      },
      error: (error: any) => {
        console.error(error);
      }
    });
  }

  public sendMessage() {
    if (!this.currentSession || !this.currentUser) {
      return;
    }

    const content = this.messageContent.trim();
    if (!content) {
      return;
    }

    this.chatWsService.sendMessage(this.currentSession.id, content, this.currentUser.username);
    this.messageContent = '';
  }

}
