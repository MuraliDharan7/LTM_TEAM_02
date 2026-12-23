package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.Team;

public class MatchDAOImpl implements MatchDAO {

    private Connection connection;

    public MatchDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addMatch(Match match) throws SQLException {

        String sql =
                "INSERT INTO matches " +
                "(first_team_id, second_team_id, match_date, " +
                "venue, result, status, winner_team_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt =
                connection.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(
                    1, match.getFirstTeam().getTeamId());

            stmt.setInt(
                    2, match.getSecondTeam().getTeamId());

            if (match.getMatchDate() != null) {
                stmt.setDate(
                        3,
                        new java.sql.Date(
                                match.getMatchDate().getTime()));
            } else {
                stmt.setNull(3, Types.DATE);
            }

            stmt.setString(4, match.getVenue());

            stmt.setString(5, match.getResult());

            stmt.setString(6, match.getStatus());

            if (match.getWinnerTeam() != null) {
                stmt.setInt(
                        7, match.getWinnerTeam().getTeamId());
            } else {
                stmt.setNull(7, Types.INTEGER);
            }

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    @Override
    public Match getMatchById(int matchId)
            throws SQLException {

        String sql =
                "SELECT * FROM matches WHERE match_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(1, matchId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Match match = new Match();

                    match.setMatchId(
                            rs.getInt("match_id"));

                    Team firstTeam = new Team();

                    firstTeam.setTeamId(
                            rs.getInt("first_team_id"));

                    match.setFirstTeam(firstTeam);

                    Team secondTeam = new Team();

                    secondTeam.setTeamId(
                            rs.getInt("second_team_id"));

                    match.setSecondTeam(secondTeam);

                    match.setMatchDate(
                            rs.getDate("match_date"));

                    match.setVenue(
                            rs.getString("venue"));

                    match.setResult(
                            rs.getString("result"));

                    match.setStatus(
                            rs.getString("status"));

                    int winnerTeamId =
                            rs.getInt("winner_team_id");

                    if (!rs.wasNull()) {

                        Team winnerTeam = new Team();

                        winnerTeam.setTeamId(winnerTeamId);

                        match.setWinnerTeam(winnerTeam);

                    } else {

                        match.setWinnerTeam(null);
                    }

                    return match;
                }
            }
        }

        return null;
    }

    @Override
    public void updateMatch(Match match)
            throws SQLException {

        String sql =
                "UPDATE matches SET " +
                "first_team_id = ?, " +
                "second_team_id = ?, " +
                "match_date = ?, " +
                "venue = ?, " +
                "result = ?, " +
                "status = ?, " +
                "winner_team_id = ? " +
                "WHERE match_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(
                    1, match.getFirstTeam().getTeamId());

            stmt.setInt(
                    2, match.getSecondTeam().getTeamId());

            if (match.getMatchDate() != null) {

                stmt.setDate(
                        3,
                        new java.sql.Date(
                                match.getMatchDate().getTime()));

            } else {

                stmt.setNull(3, Types.DATE);
            }

            stmt.setString(4, match.getVenue());

            stmt.setString(5, match.getResult());

            stmt.setString(6, match.getStatus());

            if (match.getWinnerTeam() != null) {

                stmt.setInt(
                        7, match.getWinnerTeam().getTeamId());

            } else {

                stmt.setNull(7, Types.INTEGER);
            }

            stmt.setInt(8, match.getMatchId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteMatch(int matchId)
            throws SQLException {

        String sql =
                "DELETE FROM matches WHERE match_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(1, matchId);

            stmt.executeUpdate();
        }
    }

    @Override
    public List<Match> getAllMatches()
            throws SQLException {

        List<Match> allMatches = new ArrayList<>();

        String sql = "SELECT * FROM matches";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Match match = new Match();

                match.setMatchId(
                        rs.getInt("match_id"));

                Team firstTeam = new Team();

                firstTeam.setTeamId(
                        rs.getInt("first_team_id"));

                match.setFirstTeam(firstTeam);

                Team secondTeam = new Team();

                secondTeam.setTeamId(
                        rs.getInt("second_team_id"));

                match.setSecondTeam(secondTeam);

                match.setMatchDate(
                        rs.getDate("match_date"));

                match.setVenue(
                        rs.getString("venue"));

                match.setResult(
                        rs.getString("result"));

                match.setStatus(
                        rs.getString("status"));

                int winnerTeamId =
                        rs.getInt("winner_team_id");

                if (!rs.wasNull()) {

                    Team winnerTeam = new Team();

                    winnerTeam.setTeamId(winnerTeamId);

                    match.setWinnerTeam(winnerTeam);

                } else {

                    match.setWinnerTeam(null);
                }

                allMatches.add(match);
            }
        }

        return allMatches;
    }
}