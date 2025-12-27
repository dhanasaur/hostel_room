package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Room {
    @GeneratedValue
    @Id
    private int roomId;
    @Column
    private String roomNumber;
    @Column
    private int pricePerNight;
    @Column
    private boolean available;
    
    @ManyToOne
    @JoinColumn(name = "category_id")
    private RoomCategory roomCategory;
    
    public int getRoomId() {
        return roomId;
    }
    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }
    public String getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    public int getPricePerNight() {
        return pricePerNight;
    }
    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public RoomCategory getRoomCategory() {
        return roomCategory;
    }
    public void setRoomCategory(RoomCategory roomCategory) {
        this.roomCategory = roomCategory;
    }
}
