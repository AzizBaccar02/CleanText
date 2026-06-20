import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Conversation } from '../models/conversation.model';

@Injectable({
  providedIn: 'root'
})
export class ConversationService {
  private baseUrl = 'http://localhost:8080/api/conversations';

  constructor(private http: HttpClient) {}

  // GET /api/conversations
  getMyConversations(): Observable<Conversation[]> {
    return this.http.get<Conversation[]>(this.baseUrl);
  }

  // POST /api/conversations/with/{otherUserId}
  startWithUser(otherUserId: number): Observable<any> {
    return this.http.post<Conversation>(`${this.baseUrl}/with/${otherUserId}`, {});
  }

}
