package com.example.hotel_app.controller;

import com.example.hotel_app.entity.Hotel;
import com.example.hotel_app.entity.Reservation;
import com.example.hotel_app.feign.HotelServiceClient;
import com.example.hotel_app.feign.ReservationServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HotelAppController {

    private final HotelServiceClient hotelClient;
    private final ReservationServiceClient reservationClient;

    @Autowired
    public HotelAppController(HotelServiceClient hotelClient, ReservationServiceClient reservationClient) {
        this.hotelClient = hotelClient;
        this.reservationClient = reservationClient;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    // ===== HOTELS =====
    @GetMapping("/hotels")
    public String viewHotels(Model model) {
        List<Hotel> hotels = hotelClient.getAllHotels();
        model.addAttribute("hotels", hotels);
        model.addAttribute("hotelForm", new Hotel());
        return "hotels";
    }

    @PostMapping("/hotels")
    public String addHotel(@ModelAttribute("hotelForm") Hotel hotel) {
        hotelClient.createHotel(hotel);
        return "redirect:/hotels";
    }

    // ===== RESERVATIONS =====
    @GetMapping("/reservations")
    public String viewReservations(Model model) {
        List<Reservation> reservations = reservationClient.getAllReservations();
        model.addAttribute("reservations", reservations);
        model.addAttribute("reservationForm", new Reservation());
        return "reservations";
    }

    @PostMapping("/reservations")
    public String addReservation(@ModelAttribute("reservationForm") Reservation reservation) {
        reservationClient.createReservation(reservation);
        return "redirect:/reservations";
    }
}
