export interface CreateSessionRequest {
  userId: string;
}

export interface ChatSession {
  id: number;
  userId: string;
  status: string;
  createdAt: string;
}

export interface ChatMessage {
  id: number;
  session: ChatSession;
  sender: string;
  content: string;
  sendAt: string;
}
