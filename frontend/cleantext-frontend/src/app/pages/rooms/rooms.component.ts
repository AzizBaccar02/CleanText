import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';
import { RoomService } from '../../services/room.service';
import { Room } from '../../models/room.model';

@Component({
  selector: 'app-rooms',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './rooms.component.html',
  styleUrl: './rooms.component.scss'
})
export class RoomsComponent implements OnInit {

  rooms: Room[] = [];
  loading = false;
  creating = false;
  errorMsg: string | null = null;

  constructor(
    private roomService: RoomService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadRooms();
  }

  loadRooms(): void {
    this.loading = true;
    this.errorMsg = null;

    this.roomService.getRooms().subscribe({
      next: (data) => {
        this.rooms = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
        this.errorMsg = 'Failed to load rooms';
      }
    });
  }

  createRoom(): void {
    const name = prompt('Enter room name:');
    if (!name || !name.trim()) {
      return;
    }
    this.creating = true;
    this.errorMsg = null;

    this.roomService.createRoom(name.trim()).subscribe({
      next: (room) => {
        this.rooms.push(room);
        this.creating = false;
      },
      error: (err) => {
        console.error(err);
        this.creating = false;
        this.errorMsg = 'Failed to create room';
      }
    });
  }

  openRoom(room: Room): void {
    // on préparera plus tard la page /rooms/:id (chat)
    this.router.navigate(['/rooms', room.id]);
  }
}
