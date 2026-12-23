package com.edutech.progressive.dao;

import com.edutech.progressive.entity.Team;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TeamDAOImpl implements TeamDAO {

    private Connection connection;

    public TeamDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addTeam(Team team) throws SQLException {

        String sql = "INSERT INTO team "
                + "(team_name, location, owner_name, establishment_year) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt =
                connection.prepareStatement(
                        sql,
                        Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, team.getTeamName());
            stmt.setString(2, team.getLocation());
            stmt.setString(3, team.getOwnerName());
            stmt.setInt(4, team.getEstablishmentYear());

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
    public Team getTeamById(int teamId) throws SQLException {

        String sql = "SELECT * FROM team WHERE team_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(1, teamId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Team team = new Team();

                    team.setTeamId(rs.getInt("team_id"));
                    team.setTeamName(rs.getString("team_name"));
                    team.setLocation(rs.getString("location"));
                    team.setOwnerName(rs.getString("owner_name"));
                    team.setEstablishmentYear(
                            rs.getInt("establishment_year"));

                    return team;
                }
            }
        }

        return null;
    }

    @Override
    public void updateTeam(Team team) throws SQLException {

        String sql = "UPDATE team SET "
                + "team_name = ?, "
                + "location = ?, "
                + "owner_name = ?, "
                + "establishment_year = ? "
                + "WHERE team_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setString(1, team.getTeamName());
            stmt.setString(2, team.getLocation());
            stmt.setString(3, team.getOwnerName());
            stmt.setInt(4, team.getEstablishmentYear());
            stmt.setInt(5, team.getTeamId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteTeam(int teamId) throws SQLException {

        String sql = "DELETE FROM team WHERE team_id = ?";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql)) {

            stmt.setInt(1, teamId);

            stmt.executeUpdate();
        }
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {

        List<Team> teams = new ArrayList<>();

        String sql = "SELECT * FROM team";

        try (PreparedStatement stmt =
                connection.prepareStatement(sql);

             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Team team = new Team();

                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name"));
                team.setLocation(rs.getString("location"));
                team.setOwnerName(rs.getString("owner_name"));
                team.setEstablishmentYear(
                        rs.getInt("establishment_year"));

                teams.add(team);
            }
        }

        return teams;
    }
}