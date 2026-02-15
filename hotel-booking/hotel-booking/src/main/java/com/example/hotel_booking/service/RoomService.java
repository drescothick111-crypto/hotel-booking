package com.example.hotel_booking.service;

import com.example.hotel_booking.model.Room;
import java.util.List;

public interface RoomService {

    Room createRoom(Room room);

    Room updateRoom(Long id, Room room);

    void deleteRoom(Long id);

    Room getRoomById(Long id);

    List<Room> getAllRooms();

    boolean checkAvailability(Long roomId);
}