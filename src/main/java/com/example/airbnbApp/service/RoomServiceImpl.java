package com.example.airbnbApp.service;

import com.example.airbnbApp.dto.RoomDTO;
import com.example.airbnbApp.entity.Hotel;
import com.example.airbnbApp.entity.Room;
import com.example.airbnbApp.exceptions.ResourceNotFoundException;
import com.example.airbnbApp.repository.HotelRepository;
import com.example.airbnbApp.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService{

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;
    private final ModelMapper modelMapper;

    @Override
    public RoomDTO createNewRoom(Long hotelId, RoomDTO roomDTO){
        log.info("Creating new room");
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));

        Room room = modelMapper.map(roomDTO, Room.class);
        room.setHotel(hotel);
        if(hotel.getActive()){
            inventoryService.initializeRoomForAYear(room);
        }
        room = roomRepository.save(room);
        log.info("Successfully created room with id: {}", room.getId());
        return modelMapper.map(room, RoomDTO.class);
    }

    @Override
    public List<RoomDTO> getAllRooms(Long hotelId) {
        log.info("Fetching rooms for hotelId: {}", hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));

        return hotel.getRooms()
                .stream()
                .map((element) -> modelMapper.map(element, RoomDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoomDTO getRoomById(Long roomId) {
        log.info("Fetching room with id: {}", roomId);
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        return modelMapper.map(room, RoomDTO.class);
    }

    @Override
    @Transactional
    public void deleteRoomById(Long roomId) {
        log.info("Deleting room with id: {}", roomId);
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        inventoryService.deleteFutureInventories(room);
        roomRepository.delete(room);
        log.info("Deleted room with id: {}", roomId);
    }

    @Override
    public RoomDTO updateRoomById(Long roomId, RoomDTO roomDTO) {
        log.info("Updating room with id: {}", roomId);
        Room room = roomRepository
                .findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        modelMapper.getConfiguration().setSkipNullEnabled(true);
        modelMapper.map(roomDTO, room);
        log.info("Updated room with id: {}", roomId);
        return modelMapper.map(room,RoomDTO.class);
    }
}
