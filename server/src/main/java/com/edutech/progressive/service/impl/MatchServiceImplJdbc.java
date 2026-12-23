package com.edutech.progressive.service.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.dao.MatchDAO;
import com.edutech.progressive.dao.MatchDAOImpl;
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.service.MatchService;

public class MatchServiceImplJdbc implements MatchService {

    private MatchDAO matchDAO;

    public MatchServiceImplJdbc() throws SQLException {

        Connection connection =
                DatabaseConnectionManager.getConnection();

        this.matchDAO = new MatchDAOImpl(connection);
    }

    @Override
    public List<Match> getAllMatches() throws SQLException {

        return matchDAO.getAllMatches();
    }

    @Override
    public Integer addMatch(Match match) throws SQLException {

        return matchDAO.addMatch(match);
    }

    @Override
    public Match getMatchById(int matchId) throws SQLException {

        return matchDAO.getMatchById(matchId);
    }

    @Override
    public void updateMatch(Match match) throws SQLException {

        matchDAO.updateMatch(match);
    }

    @Override
    public void deleteMatch(int matchId) throws SQLException {

        matchDAO.deleteMatch(matchId);
    }
}