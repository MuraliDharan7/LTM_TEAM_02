package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.service.impl.MatchServiceImplJpa;
import com.edutech.progressive.exception.NoMatchesFoundException;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
public class MatchController {
 
    @Autowired
    private MatchServiceImplJpa matchService;
 
    // GET ALL MATCHES
    @GetMapping("/match")
    public ResponseEntity<List<Match>> getAllMatches() {
 
        try {
            return ResponseEntity.status(200)
                    .body(matchService.getAllMatches());
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // GET MATCH BY ID
    @GetMapping("/match/{matchId}")
    public ResponseEntity<Match> getMatchById(
            @PathVariable int matchId) {
 
        try {
            return ResponseEntity.status(200)
                    .body(matchService.getMatchById(matchId));
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // ADD MATCH
    @PostMapping("/match")
    public ResponseEntity<Integer> addMatch(
            @RequestBody Match match) {
 
        try {
            return ResponseEntity.status(201)
                    .body(matchService.addMatch(match));
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // UPDATE MATCH
    @PutMapping("/match/{matchId}")
    public ResponseEntity<Void> updateMatch(
            @PathVariable int matchId,
            @RequestBody Match match) {
 
        try {
            match.setMatchId(matchId);
 
            matchService.updateMatch(match);
 
            return ResponseEntity.status(200).body(null);
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // DELETE MATCH
    @DeleteMapping("/match/{matchId}")
    public ResponseEntity<Void> deleteMatch(
            @PathVariable int matchId) {
 
        try {
            matchService.deleteMatch(matchId);
 
            return ResponseEntity.status(204).body(null);
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    // GET MATCHES BY STATUS
    @GetMapping("/match/status/{status}")
    public ResponseEntity<?> getAllMatchesByStatus(
            @PathVariable String status) {
 
        try {
            return ResponseEntity.status(200)
                    .body(matchService.getAllMatchesByStatus(status));
 
        } catch (NoMatchesFoundException e) {
            return ResponseEntity.status(404)
                    .body(e.getMessage());
 
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Internal Server Error");
        }
    }
}