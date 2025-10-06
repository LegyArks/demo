package com.example.hotel_service.entity;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.*;

@Entity
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hotelId;
    private String name;
    private String location;

    @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL)
    private List<Room> rooms;

	public Hotel(Long hotelId, String name, String location) {
		super();
		this.hotelId = hotelId;
		this.name = name;
		this.location = location;
	}

	public Hotel(Long hotelId, String name, String location, List<Room> rooms) {
		super();
		this.hotelId = hotelId;
		this.name = name;
		this.location = location;
		this.rooms = rooms;
	}

	public Hotel() {
		super();
	}

	public Long getHotelId() {
		return hotelId;
	}

	public void setHotelId(Long hotelId) {
		this.hotelId = hotelId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}

	@Override
	public String toString() {
		return "Hotel [hotelId=" + hotelId + ", name=" + name + ", location=" + location + ", rooms=" + rooms + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(hotelId, location, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Hotel other = (Hotel) obj;
		return Objects.equals(hotelId, other.hotelId) && Objects.equals(location, other.location)
				&& Objects.equals(name, other.name);
	}

    
}