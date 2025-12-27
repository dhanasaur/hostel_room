package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService roomCategoryService;

    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody(required = false) RoomCategory roomCategory) {
        if (roomCategory == null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory saved = roomCategoryService.save(roomCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<?> getAllCategories() {
        List<RoomCategory> categories = roomCategoryService.findAll();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        RoomCategory category = roomCategoryService.findById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Room category not found");
        }
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @RequestBody RoomCategory roomCategory) {
        RoomCategory updated = roomCategoryService.update(id, roomCategory);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        roomCategoryService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getCategoriesWithPagination(@PathVariable int page, @PathVariable int size) {
        Page<RoomCategory> categories = roomCategoryService.findAll(PageRequest.of(page, size));
        return ResponseEntity.ok(categories);
    }
}