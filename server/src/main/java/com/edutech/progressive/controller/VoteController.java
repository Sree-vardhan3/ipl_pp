package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Vote;
import com.edutech.progressive.service.VoteService;
import com.edutech.progressive.service.impl.VoteServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/vote")
public class VoteController {

    private VoteServiceImpl voteServiceImpl;
    @Autowired
    public VoteController(VoteServiceImpl voteServiceImpl) {
        this.voteServiceImpl = voteServiceImpl;
    }

    @GetMapping
    public ResponseEntity<List<Vote>> getAllVotes() {
        return ResponseEntity.ok(voteServiceImpl.getAllVotes());
    }
    @PostMapping
    public ResponseEntity<Integer> createVote(Vote vote) {
        return ResponseEntity.status(HttpStatus.CREATED).body(voteServiceImpl.createVote(vote));
    }
    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> getVotesCountOfAllCategories() {
        return ResponseEntity.ok(voteServiceImpl.getVotesCountOfAllCategories());
    }
}
