package com.example.hotel_app.feign;

import com.example.hotel_app.entity.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "hotel-service", url = "http://localhost:8082")
public interface HotelServiceClient {
	
    @GetMapping("/hotels")
    List<Hotel> getAllHotels();
    
    @PostMapping("/hotels")
    Hotel createHotel(@RequestBody Hotel hotel);
}
