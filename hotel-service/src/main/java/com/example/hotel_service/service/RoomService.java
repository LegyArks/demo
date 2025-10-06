package com.example.hotel_service.service;

import com.example.hotel_service.entity.Room;

public interface RoomService {
	
	public Room addRoom(Room room);
	
	public Room getRoomById(Long Id);

}