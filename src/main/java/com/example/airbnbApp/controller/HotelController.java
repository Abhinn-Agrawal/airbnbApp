package com.example.airbnbApp.controller;

import com.example.airbnbApp.dto.HotelDTO;
import com.example.airbnbApp.service.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/hotels")
@Slf4j
public class HotelController {
    private final HotelService hotelService;

    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelDTO> getHotelById(@PathVariable Long hotelId){
        log.info("getHotelById API called");
        return ResponseEntity.ok(hotelService.getHotelById(hotelId));
    }

    @PostMapping
    public ResponseEntity<HotelDTO> createNewHotel(@RequestBody HotelDTO hotelDTO) {
        log.info("createNewHotel() API called");
        return new ResponseEntity<>(hotelService.createNewHotel(hotelDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<HotelDTO> updateHotelById(@PathVariable Long hotelId, @RequestBody HotelDTO hotelDTO) {
        log.info("updateHotel() API called");
        return ResponseEntity.ok(hotelService.updateHotelById(hotelId, hotelDTO));
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<Void> deleteHotelById(@PathVariable Long hotelId){
        log.info("deleteHotelById() API called");
        hotelService.deleteHotelById(hotelId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{hotelId}/activate")
    public ResponseEntity<Void> activateHotel(@PathVariable Long hotelId){
        log.info("activateHotel API called");
        hotelService.activateHotel(hotelId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{hotelId}/deactivate")
    public ResponseEntity<Void> deactivateHotel(@PathVariable Long hotelId){
        log.info("deactivateHotel API called");
        hotelService.deactivateHotel(hotelId);
        return ResponseEntity.noContent().build();
    }
}
