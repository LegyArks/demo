package com.example.hotel_service.service;

import com.example.hotel_service.entity.Hotel;

import java.util.List;

public interface HotelService {
	
    Hotel addHotel(Hotel hotel);
    
    Hotel getHotelById(Long id);
    
    List<Hotel> getAllHotels();
}
