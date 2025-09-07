package com.minimundos.room.reserve.services;

import com.minimundos.room.reserve.model.Room;
import com.minimundos.room.reserve.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository){
        this.roomRepository = roomRepository;
    }

    public List<Room> roomList(){
        return roomRepository.findAll();
    }

    public Optional<Room> searchById(Long id){
        return roomRepository.findById(id);
    }

    public Room saveRoom(Room room){
        return roomRepository.save(room);
    }

    public void deleteRoom(Long id){
        roomRepository.deleteById(id);
    }
}
