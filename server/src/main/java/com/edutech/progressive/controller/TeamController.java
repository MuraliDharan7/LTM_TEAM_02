package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Team;
 
import com.edutech.progressive.service.impl.TeamServiceImplJpa;
import com.edutech.progressive.service.impl.TeamServiceImplArraylist;
 
import com.edutech.progressive.exception.TeamDoesNotExistException;
import com.edutech.progressive.exception.TeamAlreadyExistsException;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
import java.sql.SQLException;
 
@RestController
@RequestMapping("/team")
public class TeamController {
 
    @Autowired
    private TeamServiceImplJpa jpaService;
 
    @Autowired
    private TeamServiceImplArraylist arrayListService;
 
    // GET ALL TEAMS FROM DATABASE
    @GetMapping
    public ResponseEntity<List<Team>> getAllTeams() {
        try {
            return ResponseEntity.status(200)
                    .body(jpaService.getAllTeams());
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // GET TEAM BY ID
    @GetMapping("/{teamId}")
    public ResponseEntity<?> getTeamById(
            @PathVariable int teamId) {
 
        try {
            Team team = jpaService.getTeamById(teamId);
 
            return ResponseEntity.status(200).body(team);
 
        } catch (TeamDoesNotExistException e) {
            return ResponseEntity.status(404)
                    .body(e.getMessage());
 
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Internal Server Error");
        }
    }
 
    // ADD TEAM TO DATABASE
    @PostMapping
    public ResponseEntity<?> addTeam(
            @RequestBody Team team) {
 
        try {
            int teamId = jpaService.addTeam(team);
 
            return ResponseEntity.status(201).body(teamId);
 
        } catch (TeamAlreadyExistsException e) {
            return ResponseEntity.status(400)
                    .body(e.getMessage());
 
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Internal Server Error");
        }
    }
 
    // UPDATE TEAM
    @PutMapping("/{teamId}")
    public ResponseEntity<?> updateTeam(
            @PathVariable int teamId,
            @RequestBody Team team) {
 
        try {
            team.setTeamId(teamId);
 
            jpaService.updateTeam(team);
 
            return ResponseEntity.status(200).body(null);
 
        } catch (TeamAlreadyExistsException e) {
            return ResponseEntity.status(400)
                    .body(e.getMessage());
 
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Internal Server Error");
        }
    }
 
    // DELETE TEAM
    @DeleteMapping("/{teamId}")
    public ResponseEntity<Void> deleteTeam(
            @PathVariable int teamId) {
 
        try {
            jpaService.deleteTeam(teamId);
 
            return ResponseEntity.status(204).body(null);
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // GET ALL TEAMS FROM ARRAYLIST
    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Team>> getAllTeamsFromArrayList() {
 
        try {
            return ResponseEntity.status(200)
                    .body(arrayListService.getAllTeams());
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // ADD TEAM TO ARRAYLIST
    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addTeamToArrayList(
            @RequestBody Team team) {
 
        try {
            return ResponseEntity.status(201)
                    .body(arrayListService.addTeam(team));
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // GET SORTED TEAMS FROM ARRAYLIST
    @GetMapping("/fromArrayList/sorted")
    public ResponseEntity<List<Team>>
            getAllTeamsSortedByNameFromArrayList() {
 
        try {
            return ResponseEntity.status(200)
                    .body(arrayListService.getAllTeamsSortedByName());
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}