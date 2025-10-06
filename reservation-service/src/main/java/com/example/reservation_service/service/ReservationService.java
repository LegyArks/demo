package com.example.reservation_service.service;

import com.example.reservation_service.entity.Reservation;
import java.util.List;

public interface ReservationService {
    Reservation addReservation(Reservation reservation);
    Reservation getReservationById(Long id);
    List<Reservation> getAllReservations();
}
