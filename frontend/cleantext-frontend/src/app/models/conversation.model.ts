export interface Conversation {
    id: number;
    user1Id: number;
    user1Username: string;
    user2Id: number;
    user2Username: string;
    createdAt: string;
    lastMessagePreview: string;
    lastMessageTime?: string;
    unreadCount: number;
    lastMessage?: string;
}