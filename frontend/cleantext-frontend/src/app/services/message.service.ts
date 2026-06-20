import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Message } from '../models/message.model';

@Injectable({
  providedIn: 'root'
})
export class MessageService {
  private baseUrl = 'http://localhost:8080/api/messages';

  constructor(private http: HttpClient) {}

  // ================== ROOMS ==================

  // GET /api/messages/room/{roomId}
  getRoomMessages(roomId: number): Observable<Message[]> {
    return this.http.get<Message[]>(`${this.baseUrl}/room/${roomId}`);
  }

  // POST /api/messages/room/{roomId}
  sendTextMessage(roomId: number, content: string): Observable<Message> {
    return this.http.post<Message>(`${this.baseUrl}/room/${roomId}`, {
      content
    });
  }

  // POST /api/messages/room/{roomId}/voice  (multipart)
  sendVoiceMessage(roomId: number, file: File): Observable<Message> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post<Message>(
      `${this.baseUrl}/room/${roomId}/voice`,
      formData
    );
  }

  // ================= CONVERSATIONS =================

  // GET /api/messages/conversation/{convId}
  getConversationMessages(convId: number): Observable<Message[]> {
    return this.http.get<Message[]>(`${this.baseUrl}/conversation/${convId}`);
  }

  // POST /api/messages/conversation/{convId}
  sendConversationText(convId: number, content: string): Observable<Message> {
    return this.http.post<Message>(
      `${this.baseUrl}/conversation/${convId}`,
      { content }
    );
  }

  // POST /api/messages/conversation/{convId}/voice
  sendConversationVoice(convId: number, file: File): Observable<Message> {
    const formData = new FormData();
    formData.append('file', file);
    return this.http.post<Message>(
      `${this.baseUrl}/conversation/${convId}/voice`,
      formData
    );
  }
}
