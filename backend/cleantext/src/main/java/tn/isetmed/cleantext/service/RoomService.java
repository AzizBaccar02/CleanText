package tn.isetmed.cleantext.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.isetmed.cleantext.dto.CreateRoomRequest;
import tn.isetmed.cleantext.dto.RoomDto;
import tn.isetmed.cleantext.entity.Room;
import tn.isetmed.cleantext.entity.User;
import tn.isetmed.cleantext.repository.RoomRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final UserService userService;

    public List<Room> findAll() {
        return roomRepository.findAll();
    }

    public List<RoomDto> getAllRooms() {
        return roomRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public RoomDto createRoom(CreateRoomRequest req) {
        User current = userService.getCurrentUserEntity();
        Room room = Room.builder()
                .name(req.getName())
                .createdBy(current)
                .build();
        roomRepository.save(room);
        return mapToDto(room);
    }

    private RoomDto mapToDto(Room room) {
        return RoomDto.builder()
                .id(room.getId())
                .name(room.getName())
                .createdById(room.getCreatedBy() != null ? room.getCreatedBy().getId() : null)
                .createdByUsername(room.getCreatedBy() != null ? room.getCreatedBy().getUsername() : null)
                .createdAt(room.getCreatedAt())
                .build();
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Room not found with id " + id
        ));
    }
}
