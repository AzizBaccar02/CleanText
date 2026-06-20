export interface Message {
  id: number;
  content: string ;
  cleanContent: string | null;
  clean: boolean;
  flagReason: string | null;
  createdAt: string;
  senderId: number;
  senderUsername: string;
  audioUrl?: string | null;
  voice?: boolean;
}
