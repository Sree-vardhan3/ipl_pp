package com.edutech.progressive.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.edutech.progressive.entity.Vote;

@Repository
public interface VoteRepository extends JpaRepository<Vote,Integer> {
    Long countByCategory(String category);
    @Transactional
    @Modifying
    @Query("delete from Vote v where v.team.teamId=:teamId")
    void deleteByTeamId(@Param("teamId")int teamId);
     @Transactional
    @Modifying
    @Query("delete from Vote v where v.cricketer.cricketerId=:cricketerId")
    void deletByCricketerId(@Param("cricketerId") int cricketerId);


}
