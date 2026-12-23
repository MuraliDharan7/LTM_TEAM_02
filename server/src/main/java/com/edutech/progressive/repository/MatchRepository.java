package com.edutech.progressive.repository;

import com.edutech.progressive.entity.Match;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Integer> {

    Match findByMatchId(int matchId);

    List<Match> findAllByStatus(String status);

    @Modifying
    @Transactional
    @Query(
        value = "DELETE FROM matches " +
                "WHERE first_team_id = :teamId " +
                "OR second_team_id = :teamId " +
                "OR winner_team_id = :teamId",
        nativeQuery = true
    )
    void deleteByTeamId(@Param("teamId") int teamId);
}