import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { MessageService } from '../services/message.service';
import { Message } from '../models/message.model';
import { AuthService } from '../services/auth.service';

@Component({
  selector: 'app-conversation-chat',
  standalone: true,
  // add RouterModule here so routerLink works
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './conversation-chat.component.html',
  styleUrl: './conversation-chat.component.scss'
})
export class ConversationChatComponent implements OnInit {
  convId!: number;
  messages: Message[] = [];
  loading = false;
  errorMsg: string | null = null;
  title = '';

  newMessage = '';
  sending = false;

  selectedFile: File | null = null;
  sendingVoice = false;

  constructor(
    private route: ActivatedRoute,
    private messageService: MessageService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.convId = Number(this.route.snapshot.paramMap.get('id'));

    //  read the title sent from the conversations list
    const state = history.state as { title?: string };
    this.title = state?.title || `Conversation ${this.convId}`;
    
    this.loadMessages();
  }

  get currentUsername(): string | null {
    return this.authService.getUsername();
  }

  isMine(msg: Message): boolean {
    return !!this.currentUsername && msg.senderUsername === this.currentUsername;
  }

  getAudioUrl(msg: Message): string {
    if (!msg.audioUrl) return '';
    // backend returns "uploads/voice/xxx.m4a"
    return `http://localhost:8080/${msg.audioUrl}`;
  }

  loadMessages(): void {
    this.loading = true;
    this.errorMsg = null;

    this.messageService.getConversationMessages(this.convId).subscribe({
      next: (data) => {
        this.messages = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
        this.errorMsg = 'Failed to load messages';
      }
    });
  }

  sendText(): void {
    if (!this.newMessage.trim()) {
      return;
    }
    this.sending = true;
    this.errorMsg = null;

    this.messageService
      .sendConversationText(this.convId, this.newMessage.trim())
      .subscribe({
        next: (msg) => {
          this.messages.push(msg);
          this.newMessage = '';
          this.sending = false;
        },
        error: (err) => {
          console.error(err);
          this.sending = false;
          this.errorMsg = 'Failed to send message';
        }
      });
  }

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      this.selectedFile = input.files[0];
    } else {
      this.selectedFile = null;
    }
  }

  sendVoice(): void {
    if (!this.selectedFile) return;

    this.sendingVoice = true;
    this.errorMsg = null;

    this.messageService
      .sendConversationVoice(this.convId, this.selectedFile)
      .subscribe({
        next: (msg) => {
          this.messages.push(msg);
          this.selectedFile = null;
          this.sendingVoice = false;
        },
        error: (err) => {
          console.error(err);
          this.sendingVoice = false;
          this.errorMsg = 'Failed to send voice message';
        }
      });
  }

  isVoice(msg: Message): boolean {
    return !!msg.voice && !!msg.audioUrl;
  }
}
