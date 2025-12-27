package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {
    
    @Autowired
    private RoomCategoryRepo roomCategoryRepo;
    
    @Override
    public RoomCategory save(RoomCategory roomCategory) {
        return roomCategoryRepo.save(roomCategory);
    }
    
    @Override
    public List<RoomCategory> findAll() {
        return roomCategoryRepo.findAll();
    }
    
    @Override
    public RoomCategory findById(Long id) {
        return roomCategoryRepo.findById(id).orElse(null);
    }
    
    @Override
    public RoomCategory update(Long id, RoomCategory roomCategory) {
        roomCategory.setCategoryId(id);
        return roomCategoryRepo.save(roomCategory);
    }
    
    @Override
    public void deleteById(Long id) {
        roomCategoryRepo.deleteById(id);
    }
    
    @Override
    public Page<RoomCategory> findAll(Pageable pageable) {
        return roomCategoryRepo.findAll(pageable);
    }
}