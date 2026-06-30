package com.guesthouse.repository;

import com.guesthouse.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Integer> {
    List<Room> findByRoomTypeAndStatus(String roomType, String status);
    List<Room> findByRoomType(String roomType);
}