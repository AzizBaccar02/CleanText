package tn.isetmed.cleantext.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.isetmed.cleantext.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
