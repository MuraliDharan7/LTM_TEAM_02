package com.edutech.progressive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.TicketBooking;

@Repository
public interface TicketBookingRepository
        extends JpaRepository<TicketBooking, Integer> {

    List<TicketBooking> findByEmail(String email);

    @Modifying
    @Transactional
    @Query(
        value = "DELETE FROM ticket_booking " +
                "WHERE match_id IN (" +
                "SELECT match_id FROM matches " +
                "WHERE first_team_id = :teamId " +
                "OR second_team_id = :teamId " +
                "OR winner_team_id = :teamId)",
        nativeQuery = true
    )
    void deleteByTeamId(@Param("teamId") int teamId);

    @Modifying
    @Transactional
    @Query(
        value = "DELETE FROM ticket_booking " +
                "WHERE match_id = :matchId",
        nativeQuery = true
    )
    void deleteByMatchId(@Param("matchId") int matchId);
}