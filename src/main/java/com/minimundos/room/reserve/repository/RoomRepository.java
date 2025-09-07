package com.minimundos.room.reserve.repository;

import com.minimundos.room.reserve.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long>{
}
