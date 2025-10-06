package com.example.hotel_app.feign;

import com.example.hotel_app.entity.Reservation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient(name = "reservation-service", url = "http://localhost:8081")
public interface ReservationServiceClient {
	
    @GetMapping("/reservations")
    List<Reservation> getAllReservations();
    
    @PostMapping("/reservations")
    Reservation createReservation(@RequestBody Reservation reservation);

}
