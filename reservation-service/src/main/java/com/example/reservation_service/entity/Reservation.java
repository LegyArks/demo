package com.example.reservation_service.entity;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.*;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reservationId;

    private String guestName;
    private String checkInDate;
    private String checkOutDate;

    @Transient
    private List<Room> rooms;

	public Reservation(Long reservationId, String guestName, String checkInDate, String checkOutDate,
			List<Room> rooms) {
		super();
		this.reservationId = reservationId;
		this.guestName = guestName;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
		this.rooms = rooms;
	}

	public Reservation(Long reservationId, String guestName, String checkInDate, String checkOutDate) {
		super();
		this.reservationId = reservationId;
		this.guestName = guestName;
		this.checkInDate = checkInDate;
		this.checkOutDate = checkOutDate;
	}

	public Reservation() {
		super();
	}

	public Long getReservationId() {
		return reservationId;
	}

	public void setReservationId(Long reservationId) {
		this.reservationId = reservationId;
	}

	public String getGuestName() {
		return guestName;
	}

	public void setGuestName(String guestName) {
		this.guestName = guestName;
	}

	public String getCheckInDate() {
		return checkInDate;
	}

	public void setCheckInDate(String checkInDate) {
		this.checkInDate = checkInDate;
	}

	public String getCheckOutDate() {
		return checkOutDate;
	}

	public void setCheckOutDate(String checkOutDate) {
		this.checkOutDate = checkOutDate;
	}

	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}

	@Override
	public String toString() {
		return "Reservation [reservationId=" + reservationId + ", guestName=" + guestName + ", checkInDate="
				+ checkInDate + ", checkOutDate=" + checkOutDate + ", rooms=" + rooms + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(checkInDate, checkOutDate, guestName, reservationId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Reservation other = (Reservation) obj;
		return Objects.equals(checkInDate, other.checkInDate) && Objects.equals(checkOutDate, other.checkOutDate)
				&& Objects.equals(guestName, other.guestName) && Objects.equals(reservationId, other.reservationId);
	}  
    
    

    
}