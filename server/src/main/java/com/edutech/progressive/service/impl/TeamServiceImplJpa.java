package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.service.TeamService;
@Service
public class TeamServiceImplJpa implements TeamService {
    @Autowired
    private MatchRepository matchRepo;
    @Autowired
    private CricketerRepository cricketerRepository;
    private TeamRepository teamRepository;
    @Autowired
    public TeamServiceImplJpa(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }
    public List<Team> getAllTeams() throws SQLException{
        return teamRepository.findAll();
    }
    public int addTeam(Team team) throws SQLException{
        return teamRepository.save(team).getTeamId();
    }
    public List<Team> getAllTeamsSortedByName() throws SQLException{
        List<Team> teams= teamRepository.findAll();
        teams.sort(Comparator.comparing(Team:: getTeamName));
        return teams;
    }
    public Team getTeamById(int teamId) throws SQLException{
        return teamRepository.findByTeamId(teamId);
    }
    public void updateTeam(Team team) throws SQLException{
        Team old= teamRepository.findById(team.getTeamId()).orElseThrow();
        old.setEstablishmentYear(team.getEstablishmentYear());
        old.setLocation(team.getLocation());
        old.setOwnerName(team.getOwnerName());
        old.setTeamName(team.getTeamName());
        teamRepository.save(team);

    }
    public void deleteTeam (int teamId) throws SQLException{
        matchRepo.deleteByTeamId(teamId);
        cricketerRepository.deleteById(teamId);
        teamRepository.deleteById(teamId);
    }
}