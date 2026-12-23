package com.edutech.progressive.repository;

import com.edutech.progressive.entity.Cricketer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CricketerRepository extends JpaRepository<Cricketer, Integer> {

    Cricketer findByCricketerId(int cricketerId);

    List<Cricketer> findByTeam_TeamId(int teamId);

    long countByTeam_TeamId(int teamId);

    @Modifying
    @Transactional
    @Query(
        value = "DELETE FROM cricketer " +
                "WHERE team_id = :teamId",
        nativeQuery = true
    )
    void deleteByTeamId(@Param("teamId") int teamId);
}