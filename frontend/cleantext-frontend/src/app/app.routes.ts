import { Routes } from '@angular/router';

import { AuthComponent } from './pages/auth/auth.component';
import { RoomsComponent } from './pages/rooms/rooms.component';
import { RoomChatComponent } from './room-chat/room-chat.component';
import { MainLayoutComponent } from './layout/main-layout.component';
import { ConversationsComponent } from './pages/conversations/conversations.component';
import { ConversationChatComponent } from './conversation-chat/conversation-chat.component';
import { AdminModerationComponent } from './admin/admin-moderation.component';

export const routes: Routes = [
  // Page sans navbar
  { path: 'auth', component: AuthComponent },

  // Tout ce qui est "loggé" avec navbar
  {
    path: '',
    component: MainLayoutComponent,
    children: [
      { path: 'rooms', component: RoomsComponent },
      { path: 'rooms/:id', component: RoomChatComponent },

      { path: 'conversations', component: ConversationsComponent },
      { path: 'conversations/:id', component: ConversationChatComponent },

      { path: 'admin', redirectTo: 'admin/moderation', pathMatch: 'full' },
      { path: 'admin/moderation', component: AdminModerationComponent },
      
      { path: '', redirectTo: 'rooms', pathMatch: 'full' }
    ]
  },

  // Fallback
  { path: '**', redirectTo: 'auth' }
];
