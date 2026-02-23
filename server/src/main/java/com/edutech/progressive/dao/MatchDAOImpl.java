package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Match;

public class MatchDAOImpl implements MatchDAO {
    private Connection connection;
    

    public MatchDAOImpl() {
        this.connection = DatabaseConnectionManager.getConnection();
    }

    @Override
    public int addMatch(Match match) {
      String query= "insert into matches(first_team_id,second_team_id,match_date,venue,result,status,winner_team_id) values(?,?,?,?,?,?,?)";
      try {
        PreparedStatement ps= connection.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
        Date sql= new Date(match.getMatchDate().getTime());
        ps.setInt(1, match.getFirstTeamId());
        ps.setInt(2, match.getSecondTeamId());
        ps.setDate(3, sql);
        ps.setString(4, match.getVenue());
        ps.setString(5,match.getResult());
        ps.setString(6,match.getStatus());
        ps.setInt(7, match.getWinnerTeamId());
        int c= ps.executeUpdate();
        if(c>0){
            ResultSet rs= ps.getGeneratedKeys();
            rs.next();
            match.setMatchId(rs.getInt(1));
            return match.getMatchid();
        }


    } catch (SQLException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
    return -1;
      
    }

    @Override
    public Match getMatchById(int matchId) {
       String query= "select *from matches where match_id=?";
       try {
        PreparedStatement ps= connection.prepareStatement(query);
        ps.setInt(1, matchId);
        ResultSet rs= ps.executeQuery();
        if(rs.next()){
            Match m= new Match();
            m.setMatchId(rs.getInt(1));
            m.setFirstTeamId(rs.getInt(2));
            m.setSecondTeamId(rs.getInt(3));
            m.setMatchDate(rs.getDate(4));
            m.setVenue(rs.getString(5));
            m.setResult(rs.getString(6));
            m.setStatus(rs.getString(7));
            m.setWinnerTeamId(rs.getInt(8));
            return m;
        }
    } catch (SQLException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
    return null;
    }

    @Override
    public void updateMatch(Match match) {
       String query="update matches set first_team_id=?,second_team_id=?,match_date=?,venue=?,result=?,status=?,winner_team_id=? where match_id=?";
       try {
        PreparedStatement ps= connection.prepareStatement(query);
        Date sql= new Date(match.getMatchDate().getTime());
        ps.setInt(1, match.getFirstTeamId());
        ps.setInt(2, match.getSecondTeamId());
        ps.setDate(3, sql);
        ps.setString(4, match.getVenue());
        ps.setString(5,match.getResult());
        ps.setString(6,match.getStatus());
        ps.setInt(7, match.getWinnerTeamId());
        ps.setInt(8, match.getMatchid());
        ps.executeUpdate();

    } catch (SQLException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
       
    }

    @Override
    public void deleteMatch(int matchId) {
       String query="delete from matches where match_id=?";
       try {
        PreparedStatement ps= connection.prepareStatement(query);
        ps.setInt(1, matchId);
        ps.executeUpdate();
    } catch (SQLException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
       
    }

    @Override
    public List<Match> getAllMatches() {
       String query="select *from matches";
       List<Match> matches= new ArrayList<>();
       try {
        PreparedStatement ps= connection.prepareStatement(query);
        ResultSet rs= ps.executeQuery();
        while (rs.next()) {
             Match m= new Match();
            m.setMatchId(rs.getInt(1));
            m.setFirstTeamId(rs.getInt(2));
            m.setSecondTeamId(rs.getInt(3));
            m.setMatchDate(rs.getDate(4));
            m.setVenue(rs.getString(5));
            m.setResult(rs.getString(6));
            m.setStatus(rs.getString(7));
            m.setWinnerTeamId(rs.getInt(8));
            matches.add(m);
        }
    } catch (SQLException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
    return matches;

    }
    
}
