package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Team;

import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.repository.TicketBookingRepository;

import com.edutech.progressive.service.TeamService;

import com.edutech.progressive.exception.TeamAlreadyExistsException;
import com.edutech.progressive.exception.TeamDoesNotExistException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

@Service
public class TeamServiceImplJpa implements TeamService {

    private final TeamRepository teamRepository;

    @Autowired
    private CricketerRepository cricketerRepository;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private TicketBookingRepository ticketBookingRepository;

    @Autowired
    public TeamServiceImplJpa(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {

        return teamRepository.findAll();
    }

    @Override
    public int addTeam(Team team) throws SQLException {

        Team existingTeam =
                teamRepository.findByTeamName(team.getTeamName());

        if (existingTeam != null) {
            throw new TeamAlreadyExistsException(
                    "Team already exists with name: "
                            + team.getTeamName());
        }

        Team savedTeam = teamRepository.save(team);

        return savedTeam.getTeamId();
    }

    @Override
    public List<Team> getAllTeamsSortedByName()
            throws SQLException {

        List<Team> teams =
                new ArrayList<>(teamRepository.findAll());

        teams.sort(
                Comparator.comparing(Team::getTeamName)
        );

        return teams;
    }

    @Override
    public Team getTeamById(int teamId) throws SQLException {

        Team team = teamRepository.findByTeamId(teamId);

        if (team == null) {
            throw new TeamDoesNotExistException(
                    "Team does not exist with ID: " + teamId);
        }

        return team;
    }

    @Override
    public void updateTeam(Team team) throws SQLException {

        Team existingTeam =
                teamRepository.findByTeamName(team.getTeamName());

        if (existingTeam != null
                && existingTeam.getTeamId() != team.getTeamId()) {

            throw new TeamAlreadyExistsException(
                    "Team already exists with name: "
                            + team.getTeamName());
        }

        teamRepository.save(team);
    }

    @Override
    @Transactional
    public void deleteTeam(int teamId) throws SQLException {

        ticketBookingRepository.deleteByTeamId(teamId);

        matchRepository.deleteByTeamId(teamId);

        cricketerRepository.deleteByTeamId(teamId);

        teamRepository.deleteById(teamId);
    }
}