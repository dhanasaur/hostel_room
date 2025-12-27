package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import java.util.List;

public interface RoomService {
    Room save(Room room);
    List<Room> findAll();
    Room findById(Long id);
    Room update(Long id, Room room);
    List<Room> findByRoomCategoryCategoryName(String categoryName);
    List<Room> findByRoomNumber(String roomNumber);
}