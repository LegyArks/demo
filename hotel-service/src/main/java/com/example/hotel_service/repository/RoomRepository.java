package com.example.hotel_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotel_service.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {


}