package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.entity.Team;

public class CricketerDAOImpl implements CricketerDAO {

    private Connection connection;

    public CricketerDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addCricketer(Cricketer cricketer)
            throws SQLException {

        String sql = "INSERT INTO cricketer " +
                "(team_id, cricketer_name, age, nationality, " +
                "experience, role, total_runs, total_wickets) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt =
                connection.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, cricketer.getTeam().getTeamId());
            stmt.setString(2, cricketer.getCricketerName());
            stmt.setInt(3, cricketer.getAge());
            stmt.setString(4, cricketer.getNationality());
            stmt.setInt(5, cricketer.getExperience());
            stmt.setString(6, cricketer.getRole());
            stmt.setInt(7, cricketer.getTotalRuns());
            stmt.setInt(8, cricketer.getTotalWickets());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return -1;
    }

    @Override
    public Cricketer getCricketerById(int cricketerId)
            throws SQLException {

        String sql =
                "SELECT * FROM cricketer WHERE cricketer_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(1, cricketerId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Cricketer cricketer = new Cricketer();

                    cricketer.setCricketerId(
                            rs.getInt("cricketer_id"));

                    Team team = new Team();
                    team.setTeamId(rs.getInt("team_id"));
                    cricketer.setTeam(team);

                    cricketer.setCricketerName(
                            rs.getString("cricketer_name"));

                    cricketer.setAge(
                            rs.getInt("age"));

                    cricketer.setNationality(
                            rs.getString("nationality"));

                    cricketer.setExperience(
                            rs.getInt("experience"));

                    cricketer.setRole(
                            rs.getString("role"));

                    cricketer.setTotalRuns(
                            rs.getInt("total_runs"));

                    cricketer.setTotalWickets(
                            rs.getInt("total_wickets"));

                    return cricketer;
                }
            }
        }

        return null;
    }

    @Override
    public void updateCricketer(Cricketer cricketer)
            throws SQLException {

        String sql = "UPDATE cricketer SET " +
                "team_id = ?, " +
                "cricketer_name = ?, " +
                "age = ?, " +
                "nationality = ?, " +
                "experience = ?, " +
                "role = ?, " +
                "total_runs = ?, " +
                "total_wickets = ? " +
                "WHERE cricketer_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(1, cricketer.getTeam().getTeamId());
            stmt.setString(2, cricketer.getCricketerName());
            stmt.setInt(3, cricketer.getAge());
            stmt.setString(4, cricketer.getNationality());
            stmt.setInt(5, cricketer.getExperience());
            stmt.setString(6, cricketer.getRole());
            stmt.setInt(7, cricketer.getTotalRuns());
            stmt.setInt(8, cricketer.getTotalWickets());
            stmt.setInt(9, cricketer.getCricketerId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteCricketer(int cricketerId)
            throws SQLException {

        String sql =
                "DELETE FROM cricketer WHERE cricketer_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(1, cricketerId);

            stmt.executeUpdate();
        }
    }

    @Override
    public List<Cricketer> getAllCricketers()
            throws SQLException {

        List<Cricketer> cricketers = new ArrayList<>();

        String sql = "SELECT * FROM cricketer";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Cricketer cricketer = new Cricketer();

                cricketer.setCricketerId(
                        rs.getInt("cricketer_id"));

                Team team = new Team();
                team.setTeamId(rs.getInt("team_id"));
                cricketer.setTeam(team);

                cricketer.setCricketerName(
                        rs.getString("cricketer_name"));

                cricketer.setAge(
                        rs.getInt("age"));

                cricketer.setNationality(
                        rs.getString("nationality"));

                cricketer.setExperience(
                        rs.getInt("experience"));

                cricketer.setRole(
                        rs.getString("role"));

                cricketer.setTotalRuns(
                        rs.getInt("total_runs"));

                cricketer.setTotalWickets(
                        rs.getInt("total_wickets"));

                cricketers.add(cricketer);
            }
        }

        return cricketers;
    }
}