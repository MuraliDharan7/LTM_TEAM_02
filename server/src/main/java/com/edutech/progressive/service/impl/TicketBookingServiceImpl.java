package com.edutech.progressive.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.TicketBooking;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.repository.TicketBookingRepository;
import com.edutech.progressive.service.TicketBookingService;

@Service
public class TicketBookingServiceImpl implements TicketBookingService {

    private final TicketBookingRepository ticketBookingRepository;
    private final MatchRepository matchRepository;

    @Autowired
    public TicketBookingServiceImpl(
            TicketBookingRepository ticketBookingRepository,
            MatchRepository matchRepository) {

        this.ticketBookingRepository = ticketBookingRepository;
        this.matchRepository = matchRepository;
    }

    @Override
    public List<TicketBooking> getAllTicketBookings() {

        return ticketBookingRepository.findAll();
    }

    @Override
    public int createBooking(TicketBooking ticketBooking) {

        if (ticketBooking.getMatch() == null) {
            throw new IllegalArgumentException(
                    "Match information is required");
        }

        int matchId = ticketBooking.getMatch().getMatchId();

        Match match = matchRepository.findByMatchId(matchId);

        if (match == null) {
            throw new IllegalArgumentException(
                    "Match does not exist with ID: " + matchId);
        }

        String status = match.getStatus();

        if (status != null
                && !"Scheduled".equalsIgnoreCase(status)) {

            throw new IllegalArgumentException(
                    "Ticket booking is allowed only for Scheduled matches");
        }

        ticketBooking.setMatch(match);

        TicketBooking savedBooking =
                ticketBookingRepository.save(ticketBooking);

        return savedBooking.getBookingId();
    }

    @Override
    public void cancelBooking(int bookingId) {

        ticketBookingRepository.deleteById(bookingId);
    }

    @Override
    public List<TicketBooking> getBookingsByUserEmail(String email) {

        return ticketBookingRepository.findByEmail(email);
    }
}