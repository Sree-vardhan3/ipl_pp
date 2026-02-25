package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.TeamService;
import com.edutech.progressive.service.impl.TeamServiceImplArraylist;
import com.edutech.progressive.service.impl.TeamServiceImplJdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/team")
public class TeamController {
    @Autowired
    private TeamServiceImplArraylist teamServiceImplArraylist;
    @GetMapping
    public ResponseEntity<List<Team>> getAllTeams(){
        return null;
    }
    @GetMapping("/{teamId}")
    public ResponseEntity<Team> getTeamById(int teamId) {
        return null;
    }
    @PostMapping
    public ResponseEntity<Integer> addTeam(Team team) {
        return ResponseEntity.ok(201);
    }
    @PutMapping("/{teamId}")
    public ResponseEntity<Void> updateTeam(int teamId, Team team) {
        return null;
    }
    @DeleteMapping("/{teamId}")
    public ResponseEntity<Void> deleteTeam(int teamId) {
        return null;
    }
    @GetMapping("/fromArrayList")
    public ResponseEntity<List<Team>> getAllTeamsFromArrayList() {
                return ResponseEntity.ok(teamServiceImplArraylist.getAllTeams());
    }
    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addTeamToArrayList(Team team) {
        return ResponseEntity.status(201).body(teamServiceImplArraylist.addTeam(team));
    }
    @GetMapping("/fromArrayList/sorted")
    public ResponseEntity<List<Team>> getAllTeamsSortedByNameFromArrayList() {
                return ResponseEntity.ok(teamServiceImplArraylist.getAllTeamsSortedByName());
    }
}
