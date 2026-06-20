package tn.isetmed.cleantext.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.isetmed.cleantext.dto.CreateRoomRequest;
import tn.isetmed.cleantext.dto.RoomDto;
import tn.isetmed.cleantext.service.RoomService;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public List<RoomDto> getRooms() {
        return roomService.getAllRooms();
    }

    @PostMapping
    public RoomDto createRoom(@RequestBody CreateRoomRequest request) {
        return roomService.createRoom(request);
    }
}
