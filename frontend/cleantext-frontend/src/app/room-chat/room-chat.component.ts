import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { MessageService } from '../services/message.service';
import { Message } from '../models/message.model';

@Component({
  selector: 'app-room-chat',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './room-chat.component.html',
  styleUrl: './room-chat.component.scss'
})
export class RoomChatComponent implements OnInit {

  roomId!: number;
  messages: Message[] = [];
  loading = false;
  errorMsg: string | null = null;

  newMessage = '';
  sending = false;

  selectedFile: File | null = null;
  sendingVoice = false;

  // to know which messages are mine
  currentUsername = localStorage.getItem('auth_username') || '';

  constructor(
    private route: ActivatedRoute,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    this.roomId = Number(this.route.snapshot.paramMap.get('id'));
    this.loadMessages();
  }

  loadMessages(): void {
    this.loading = true;
    this.errorMsg = null;

    this.messageService.getRoomMessages(this.roomId).subscribe({
      next: (data: Message[]) => {
        this.messages = data;
        this.loading = false;
      },
      error: (err: any) => {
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

    this.messageService.sendTextMessage(this.roomId, this.newMessage.trim()).subscribe({
      next: (msg: Message) => {
        this.messages.push(msg);
        this.newMessage = '';
        this.sending = false;
      },
      error: (err: any) => {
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
    if (!this.selectedFile) {
      return;
    }
    this.sendingVoice = true;
    this.errorMsg = null;

    this.messageService.sendVoiceMessage(this.roomId, this.selectedFile).subscribe({
      next: (msg: Message) => {
        this.messages.push(msg);
        this.selectedFile = null;
        this.sendingVoice = false;
      },
      error: (err: any) => {
        console.error(err);
        this.sendingVoice = false;
        this.errorMsg = 'Failed to send voice message';
      }
    });
  }

  getAudioUrl(msg: Message): string {
  if (!msg.audioUrl) return '';

  // If backend ever returns a full URL, keep it
  if (msg.audioUrl.startsWith('http://') || msg.audioUrl.startsWith('https://')) {
    return msg.audioUrl;
  }

  // Otherwise, prefix with backend host
  return `http://localhost:8080/${msg.audioUrl}`;
}


  isVoice(msg: Message): boolean {
    return !!msg.voice && !!msg.audioUrl;
  }

  // message à droite si c'est moi
  isMine(msg: Message): boolean {
    return msg.senderUsername === this.currentUsername;
  }
}
