package com.example.airbnbApp.service;

import com.example.airbnbApp.dto.RoomDTO;

import java.util.List;

public interface RoomService {
    RoomDTO createNewRoom(Long hotelId, RoomDTO roomDTO);
    List<RoomDTO> getAllRooms(Long hotelId);
    RoomDTO getRoomById (Long roomId);
    void deleteRoomById(Long roomId);
    RoomDTO updateRoomById(Long roomId, RoomDTO roomDTO);
}
