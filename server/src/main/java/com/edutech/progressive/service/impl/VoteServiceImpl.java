package com.edutech.progressive.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Vote;
import com.edutech.progressive.repository.VoteRepository;
import com.edutech.progressive.service.VoteService;
@Service
public class VoteServiceImpl implements VoteService  {
    private VoteRepository voteRepository;
    
    @Autowired
    public VoteServiceImpl(VoteRepository voteRepository) {
        this.voteRepository = voteRepository;
    }

    @Override
    public List<Vote> getAllVotes() {
       return voteRepository.findAll();
    }

    @Override
    public int createVote(Vote vote) {
      return voteRepository.save(vote).getVoteId();
    }

    @Override
    public Map<String, Long> getVotesCountOfAllCategories() {
       Map<String,Long> voteCategories= new HashMap<>();
       voteCategories.put("Team", voteRepository.countByCategory("Team"));
       voteCategories.put("Batsman", voteRepository.countByCategory("Batsman"));
       voteCategories.put("Bowler", voteRepository.countByCategory("Bowler"));
       voteCategories.put("All-rounder", voteRepository.countByCategory("All-rounder"));
       voteCategories.put("Wicketkeeper", voteRepository.countByCategory("Wicketkeeper"));
        return voteCategories;
    }

}