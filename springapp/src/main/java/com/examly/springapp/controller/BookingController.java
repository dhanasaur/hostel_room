package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @PostMapping
    public void createBooking() {}

    @GetMapping("/{id}")
    public void getBookingById(@PathVariable Long id) {}
}