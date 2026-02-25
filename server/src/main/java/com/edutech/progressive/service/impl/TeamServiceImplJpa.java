package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Team;

public class TeamServiceImplJpa {
    List<Team> teams= new ArrayList<>();
    public List<Team> getAllTeams() throws SQLException{
        return teams;
    }
    public int addTeam(Team team) throws SQLException{
        return -1;
    }
    public List<Team> getAllTeamsSortedByName() throws SQLException{
        return new ArrayList<>();
    }
    public Team getTeamById(int teamId) throws SQLException{
        return null;
    }
    public void updateTeam(Team team) throws SQLException{

    }
    public void deleteTeam (int teamId) throws SQLException{

    }
}