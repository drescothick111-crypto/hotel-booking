package com.example.hotel_booking.service.impl;

import com.example.hotel_booking.exceptions.ResourceNotFoundException;
import com.example.hotel_booking.model.Room;
import com.example.hotel_booking.repository.RoomRepository;
import com.example.hotel_booking.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    @Override
    public Room createRoom(Room room) {

        // Check room number already exists
        if (roomRepository.existsByRoomNumber(room.getRoomNumber())) {
            throw new RuntimeException("Room number already exists!");
        }

        room.setActive(true);
        return roomRepository.save(room);
    }

    @Override
    public Room updateRoom(Long id, Room updatedRoom) {
        Room room = getRoomById(id);

        room.setRoomNumber(updatedRoom.getRoomNumber());
        room.setPricePerNight(updatedRoom.getPricePerNight());
        room.setActive(updatedRoom.isActive());

        return roomRepository.save(room);
    }

    @Override
    public void deleteRoom(Long id) {
        Room room = getRoomById(id);
        room.setActive(false); // Soft delete
        roomRepository.save(room);
    }

    @Override
    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room Not Found"));
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @Override
    public boolean checkAvailability(Long roomId) {
        return roomRepository.existsById(roomId);
    }
}