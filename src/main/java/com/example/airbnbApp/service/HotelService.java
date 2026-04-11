package com.example.airbnbApp.service;

import com.example.airbnbApp.dto.HotelDTO;

public interface HotelService {
    HotelDTO createNewHotel(HotelDTO hotelDTO);
    HotelDTO getHotelById(Long hotelId);
    HotelDTO updateHotelById(Long hotelId, HotelDTO hotelDTO);
    void deleteHotelById(Long hotelId);
    void activateHotel(Long hotelId);
    void deactivateHotel(Long hotelId);

}
