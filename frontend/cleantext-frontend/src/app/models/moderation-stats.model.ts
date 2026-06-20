export interface FlaggedMessage {
  id: number;
  content: string | null;
  cleanContent: string | null;
  flagReason: string | null;
  senderId: number;
  clean: boolean;
  senderUsername: string;
  context: string;
  createdAt: string;
}

export interface ModerationStats {
  totalMessages: number;
  cleanMessages: number;
  toxicMessages: number;
  toxicRatio: number;
  lastFlagged: FlaggedMessage[];
}
