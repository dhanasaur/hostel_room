package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface RoomCategoryService {
    RoomCategory save(RoomCategory roomCategory);
    List<RoomCategory> findAll();
    RoomCategory findById(Long id);
    RoomCategory update(Long id, RoomCategory roomCategory);
    void deleteById(Long id);
    Page<RoomCategory> findAll(Pageable pageable);
}