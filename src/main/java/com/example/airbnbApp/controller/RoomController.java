package com.example.airbnbApp.controller;

import com.example.airbnbApp.dto.RoomDTO;
import com.example.airbnbApp.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/hotels/{hotelId}/room")
@RequiredArgsConstructor
@Slf4j
public class RoomController {
    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<RoomDTO> createRoom(@PathVariable Long hotelId, @RequestBody RoomDTO roomDTO) {
        log.info("createRoom API called.");
        RoomDTO room = roomService.createNewRoom(hotelId, roomDTO);
        return new ResponseEntity<>(room, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomDTO>> getAllRooms(@PathVariable Long hotelId) {
        log.info("getAllRooms API called.");
        return ResponseEntity.ok(roomService.getAllRooms(hotelId));
    }

    @GetMapping("/{roomId}")
    public ResponseEntity<RoomDTO> getRoomById(@PathVariable Long roomId) {
        log.info("getRoomById API called.");
        return ResponseEntity.ok(roomService.getRoomById(roomId));
    }

    @PutMapping("/{roomId}")
    public ResponseEntity<RoomDTO> updateRoomById(@PathVariable Long roomId, @RequestBody RoomDTO roomDTO){
        log.info("updateRoomById API called.");
        return ResponseEntity.ok(roomService.updateRoomById(roomId,roomDTO));
    }

    @DeleteMapping("/{roomId}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long roomId){
        log.info("deleteRoom API called.");
        roomService.deleteRoomById(roomId);
        return ResponseEntity.noContent().build();
    }
}
