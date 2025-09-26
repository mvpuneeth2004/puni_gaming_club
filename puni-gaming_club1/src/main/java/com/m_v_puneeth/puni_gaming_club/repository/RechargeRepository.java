package com.m_v_puneeth.puni_gaming_club.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.m_v_puneeth.puni_gaming_club.entities.Recharge;


@Repository
public interface RechargeRepository extends JpaRepository<Recharge,Integer> {
	List<Recharge> findRechargeByMemberId(int Member_id);
}



