package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.impl.CricketerServiceImplJpa;
import com.edutech.progressive.exception.TeamCricketerLimitExceededException;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
public class CricketerController {
 
    @Autowired
    private CricketerServiceImplJpa cricketerService;
 
    @GetMapping("/cricketer")
    public ResponseEntity<List<Cricketer>> getAllCricketers() {
        try {
            return ResponseEntity.status(200)
                    .body(cricketerService.getAllCricketers());
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    @GetMapping("/cricketer/{cricketerId}")
    public ResponseEntity<Cricketer> getCricketerById(
            @PathVariable int cricketerId) {
 
        try {
            return ResponseEntity.status(200)
                    .body(cricketerService.getCricketerById(cricketerId));
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    @PostMapping("/cricketer")
    public ResponseEntity<?> addCricketer(
            @RequestBody Cricketer cricketer) {
 
        try {
            return ResponseEntity.status(201)
                    .body(cricketerService.addCricketer(cricketer));
 
        } catch (TeamCricketerLimitExceededException e) {
            return ResponseEntity.status(400)
                    .body(e.getMessage());
 
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("Internal Server Error");
        }
    }
 
    @PutMapping("/cricketer/{cricketerId}")
    public ResponseEntity<Void> updateCricketer(
            @PathVariable int cricketerId,
            @RequestBody Cricketer cricketer) {
 
        try {
            cricketer.setCricketerId(cricketerId);
 
            cricketerService.updateCricketer(cricketer);
 
            return ResponseEntity.status(200).body(null);
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    @DeleteMapping("/cricketer/{cricketerId}")
    public ResponseEntity<Void> deleteCricketer(
            @PathVariable int cricketerId) {
 
        try {
            cricketerService.deleteCricketer(cricketerId);
 
            return ResponseEntity.status(204).body(null);
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
 
    @GetMapping("/cricketer/cricketer/team/{teamId}")
    public ResponseEntity<List<Cricketer>> getCricketersByTeam(
            @PathVariable int teamId) {
 
        try {
            return ResponseEntity.status(200)
                    .body(cricketerService.getCricketersByTeam(teamId));
 
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}