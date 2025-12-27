package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GuestServiceImpl implements GuestService {
    
    @Autowired
    private GuestRepo guestRepo;
    
    @Override
    public Guest save(Guest guest) {
        return guestRepo.save(guest);
    }
    
    @Override
    public List<Guest> findAll() {
        return guestRepo.findAll();
    }
    
    @Override
    public Guest findById(Long id) {
        return guestRepo.findById(id).orElse(null);
    }
    
    @Override
    public Guest update(Long id, Guest guest) {
        guest.setGuestId(id);
        return guestRepo.save(guest);
    }
    
    @Override
    public List<Guest> findByPhone(String phone) {
        return guestRepo.findByPhone(phone);
    }
    
    @Override
    public List<Guest> findByEmail(String email) {
        return guestRepo.findByEmail(email);
    }
}