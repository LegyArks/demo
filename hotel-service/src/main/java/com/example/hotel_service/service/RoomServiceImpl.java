package com.example.hotel_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_service.entity.Room;
import com.example.hotel_service.repository.RoomRepository;

@Service
public class RoomServiceImpl implements RoomService {
	
	RoomRepository roomRepo;
	
	@Autowired
	public RoomServiceImpl(RoomRepository roomRepo) {
		this.roomRepo = roomRepo;
	}

	@Override
	public Room addRoom(Room room) {
		return roomRepo.save(room);
	}

	@Override
	public Room getRoomById(Long id) {
		// TODO Auto-generated method stub
		return roomRepo.findById(id).orElseThrow(() -> new RuntimeException("not found"));
	}

}
