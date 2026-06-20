import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AdminService } from '../services/admin.service';
import {
  ModerationStats,
  FlaggedMessage
} from '../models/moderation-stats.model';

@Component({
  selector: 'app-admin-moderation',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './admin-moderation.component.html',
  styleUrl: './admin-moderation.component.scss'
})
export class AdminModerationComponent implements OnInit {

  stats: ModerationStats | null = null;

  flagged: FlaggedMessage[] = [];

  loadingStats = false;
  loadingFlagged = false;

  errorMsg: string | null = null;      // for stats errors
  actionError: string | null = null;   // for warn/block errors

  actingOnId: number | null = null;    // id of message being processed

  constructor(private adminService: AdminService) {}

  ngOnInit(): void {
    this.loadStats();
    this.loadFlagged();
  }

  loadStats(): void {
    this.loadingStats = true;
    this.errorMsg = null;

    this.adminService.getModerationStats().subscribe({
      next: data => {
        this.stats = data;
        this.loadingStats = false;
      },
      error: err => {
        console.error(err);
        this.loadingStats = false;
        this.errorMsg = 'Failed to load moderation stats';
      }
    });
  }

  loadFlagged(): void {
    this.loadingFlagged = true;
    this.actionError = null;

    this.adminService.getFlaggedMessages().subscribe({
      next: data => {
        this.flagged = data;
        this.loadingFlagged = false;
      },
      error: err => {
        console.error(err);
        this.loadingFlagged = false;
        this.actionError = 'Failed to load flagged messages';
      }
    });
  }

  toxicPercent(): string {
    if (!this.stats || this.stats.totalMessages === 0) return '0%';
    const p = this.stats.toxicRatio * 100;
    return p.toFixed(1) + '%';
  }

  onWarn(msg: FlaggedMessage): void {
    this.actingOnId = msg.id;
    this.actionError = null;

    this.adminService.warnMessage(msg.id).subscribe({
      next: () => {
        this.actingOnId = null;
        // remove from pending list
        this.flagged = this.flagged.filter(m => m.id !== msg.id);
        // refresh stats
        this.loadStats();
      },
      error: err => {
        console.error(err);
        this.actingOnId = null;
        this.actionError = 'Failed to warn user';
      }
    });
  }

  onBlock(msg: FlaggedMessage): void {
    this.actingOnId = msg.id;
    this.actionError = null;

    this.adminService.blockMessage(msg.id).subscribe({
      next: () => {
        this.actingOnId = null;
        this.flagged = this.flagged.filter(m => m.id !== msg.id);
        this.loadStats();
      },
      error: err => {
        console.error(err);
        this.actingOnId = null;
        this.actionError = 'Failed to block user';
      }
    });
  }
}
