package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {
    
    @Autowired
    private RoomRepo roomRepo;
    
    @Override
    public Room save(Room room) {
        return roomRepo.save(room);
    }
    
    @Override
    public List<Room> findAll() {
        return roomRepo.findAll();
    }
    
    @Override
    public Room findById(Long id) {
        return roomRepo.findById(id).orElse(null);
    }
    
    @Override
    public Room update(Long id, Room room) {
        room.setRoomId(id.intValue());
        return roomRepo.save(room);
    }
    
    @Override
    public List<Room> findByRoomCategoryCategoryName(String categoryName) {
        return roomRepo.findByRoomCategoryCategoryName(categoryName);
    }
    
    @Override
    public List<Room> findByRoomNumber(String roomNumber) {
        return roomRepo.findByRoomNumber(roomNumber);
    }
}