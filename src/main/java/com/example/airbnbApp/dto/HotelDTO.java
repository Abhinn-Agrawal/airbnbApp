package com.example.airbnbApp.dto;

import com.example.airbnbApp.entity.HotelContactInfo;
import lombok.Data;

import java.util.List;

@Data
public class HotelDTO {
    private Long id;
    private String name;
    private String city;
    private List<String> photos;
    private List<String> amenities;
    private HotelContactInfo hotelContactInfo;
    private Boolean active;
}
