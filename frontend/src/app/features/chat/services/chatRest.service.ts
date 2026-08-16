import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { ChatMessage, ChatSession, CreateSessionRequest } from '../interfaces/chat.interface';

@Injectable({ providedIn: 'root' })
export class ChatRestService {

  private pathService = '/api/chat/sessions';
  private readonly httpClient = inject(HttpClient);

  public createSession(request: CreateSessionRequest): Observable<ChatSession> {
    return this.httpClient.post<ChatSession>(this.pathService, request);
  }

  public getAllSessions(): Observable<ChatSession[]> {
    return this.httpClient.get<ChatSession[]>(this.pathService);
  }

  public getSessionsByUserId(userId: string): Observable<ChatSession[]> {
    return this.httpClient.get<ChatSession[]>(`${this.pathService}/${userId}`);
  }

  public getMessagesBySessionId(sessionId: number): Observable<ChatMessage[]> {
    return this.httpClient.get<ChatMessage[]>(`${this.pathService}/${sessionId}/messages`);
  }

}
