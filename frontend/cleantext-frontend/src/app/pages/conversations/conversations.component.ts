import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';
import { ConversationService } from '../../services/conversation.service';
import { Conversation } from '../../models/conversation.model';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-conversations',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './conversations.component.html',
  styleUrl: './conversations.component.scss'
})
export class ConversationsComponent implements OnInit {
  conversations: Conversation[] = [];
  loading = false;
  errorMsg: string | null = null;
  searchTerm = '';

  newUserId: number | null = null;
  starting = false;

  constructor(
    private conversationService: ConversationService,
    private router: Router,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadConversations();
  }

  loadConversations(): void {
    this.loading = true;
    this.errorMsg = null;

    this.conversationService.getMyConversations().subscribe({
      next: (data) => {
        this.conversations = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
        this.errorMsg = 'Failed to load conversations';
      }
    });
  }

  // current logged username from localStorage (via AuthService)
  get currentUsername(): string | null {
    return this.authService.getUsername();
  }

  // compute the other user's name based on who is logged in
  displayTitle(conv: Conversation): string {
    const me = this.currentUsername;

    if (!me) {
      return `Conversation #${conv.id}`;
    }

    if (conv.user1Username === me) {
      return conv.user2Username || `Conversation #${conv.id}`;
    }

    if (conv.user2Username === me) {
      return conv.user1Username || `Conversation #${conv.id}`;
    }

    // fallback if something is weird
    return `${conv.user1Username} & ${conv.user2Username}`;
  }

  get filteredConversations(): Conversation[] {
    const term = this.searchTerm.trim().toLowerCase();
    if (!term) {
      return this.conversations;
    }
    return this.conversations.filter((conv) =>
      this.displayTitle(conv).toLowerCase().includes(term)
    );
  }

  openConversation(conv: Conversation): void {
    const title = this.displayTitle(conv);

    this.router.navigate(['/conversations', conv.id], {
      state: { title }
    });
  }

  startConversation(): void {
    if (this.newUserId == null) {
      return;
    }

    this.starting = true;
    this.errorMsg = null;

    this.conversationService.startWithUser(this.newUserId).subscribe({
      next: (convDto: any) => {
        this.starting = false;

        const currentUsername = localStorage.getItem('ct_username');
        const otherUsername =
          convDto.user1Username === currentUsername
            ? convDto.user2Username
            : convDto.user1Username;

        this.newUserId = null;

        this.router.navigate(['/conversations', convDto.id], {
          state: { title: otherUsername }
        });
      },
      error: (err) => {
        console.error(err);
        this.starting = false;
        this.errorMsg = 'Cannot start conversation (wrong user id ?)';
      }
    });
  }
}
