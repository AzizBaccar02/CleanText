import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ModerationStats } from '../models/moderation-stats.model';
import { FlaggedMessage } from '../models/moderation-stats.model';

@Injectable({
  providedIn: 'root'
})
export class AdminService {
  private apiUrl = 'http://localhost:8080/api/admin';

  constructor(private http: HttpClient) {}

  getModerationStats(): Observable<ModerationStats> {
    return this.http.get<ModerationStats>(`${this.apiUrl}/moderation-stats`);
  }

  getFlaggedMessages(): Observable<FlaggedMessage[]> {
    return this.http.get<FlaggedMessage[]>(`${this.apiUrl}/flagged`);
}

  warnMessage(messageId: number): Observable<void> {
    return this.http.post<void>(
      `${this.apiUrl}/messages/${messageId}/warn`,
      {}
    );
  }

  blockMessage(messageId: number): Observable<void> {
    return this.http.post<void>(
      `${this.apiUrl}/messages/${messageId}/block`,
      {}
    );
  }

}
