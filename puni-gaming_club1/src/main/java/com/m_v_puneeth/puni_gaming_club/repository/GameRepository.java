package com.m_v_puneeth.puni_gaming_club.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.m_v_puneeth.puni_gaming_club.entities.Game;

@Repository
public interface GameRepository extends JpaRepository<Game,Integer> {
}
