package com.edutech.progressive.controller;

import com.edutech.progressive.entity.TicketBooking;
import com.edutech.progressive.service.TicketBookingService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ticket")
public class TicketBookingController {

    private final TicketBookingService ticketBookingService;

    @Autowired
    public TicketBookingController(
            TicketBookingService ticketBookingService) {

        this.ticketBookingService = ticketBookingService;
    }

    @GetMapping
    public ResponseEntity<List<TicketBooking>> getAllBookings() {

        try {
            List<TicketBooking> bookings =
                    ticketBookingService.getAllTicketBookings();

            return ResponseEntity.ok(bookings);

        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping
    public ResponseEntity<Integer> createBooking(
            @RequestBody TicketBooking ticketBooking) {

        try {
            int bookingId =
                    ticketBookingService.createBooking(ticketBooking);

            return ResponseEntity.status(201).body(bookingId);

        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable int bookingId) {

        try {
            ticketBookingService.cancelBooking(bookingId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/user/{email}")
    public ResponseEntity<List<TicketBooking>> getBookingsByUserEmail(
            @PathVariable String email) {

        try {
            List<TicketBooking> bookings =
                    ticketBookingService.getBookingsByUserEmail(email);

            return ResponseEntity.ok(bookings);

        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}