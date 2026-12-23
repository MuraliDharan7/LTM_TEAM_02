package com.edutech.progressive.service.impl;
 
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
 
import com.edutech.progressive.entity.Vote;
import com.edutech.progressive.repository.VoteRepository;
 
@Service
public class VoteServiceImpl {
 
    @Autowired
    private VoteRepository voteRepository;
 
    public ResponseEntity<List<Vote>> getAllVotes() {
 
        List<Vote> votes = voteRepository.findAll();
 
        return new ResponseEntity<>(votes, HttpStatus.OK);
    }
 
    public ResponseEntity<Integer> createVote(Vote vote) {
 
        Vote savedVote = voteRepository.save(vote);
 
        return new ResponseEntity<>(
                savedVote.getVoteId(),
                HttpStatus.CREATED
        );
    }
 
    public ResponseEntity<Map<String, Long>> getVotesCountOfAllCategories() {
 
        Map<String, Long> counts = new LinkedHashMap<>();
 
        counts.put("Team", voteRepository.countByCategory("Team"));
 
        counts.put("Batsman", voteRepository.countByCategory("Batsman"));
 
        counts.put("Bowler", voteRepository.countByCategory("Bowler"));
 
        counts.put("All-rounder",
                voteRepository.countByCategory("All-rounder"));
 
        counts.put("Wicketkeeper",
                voteRepository.countByCategory("Wicketkeeper"));
 
        return new ResponseEntity<>(counts, HttpStatus.OK);
    }
}