package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.repository.TicketBookingRepository;
import com.edutech.progressive.service.MatchService;
import com.edutech.progressive.exception.NoMatchesFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;

@Service
public class MatchServiceImplJpa implements MatchService {

    private final MatchRepository matchRepository;

    @Autowired
    private TicketBookingRepository ticketBookingRepository;

    @Autowired
    public MatchServiceImplJpa(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    @Override
    public List<Match> getAllMatches() throws SQLException {

        return matchRepository.findAll();
    }

    @Override
    public Match getMatchById(int matchId) throws SQLException {

        return matchRepository.findByMatchId(matchId);
    }

    @Override
    public Integer addMatch(Match match) throws SQLException {

        Match savedMatch = matchRepository.save(match);

        return savedMatch.getMatchId();
    }

    @Override
    public void updateMatch(Match match) throws SQLException {

        matchRepository.save(match);
    }

    @Override
    @Transactional
    public void deleteMatch(int matchId) throws SQLException {

        ticketBookingRepository.deleteByMatchId(matchId);

        matchRepository.deleteById(matchId);
    }

    @Override
    public List<Match> getAllMatchesByStatus(String status) {

        List<Match> matches =
                matchRepository.findAllByStatus(status);

        if (matches == null || matches.isEmpty()) {
            throw new NoMatchesFoundException(
                    "No matches found with status: " + status);
        }

        return matches;
    }
}