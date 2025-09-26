package com.m_v_puneeth.puni_gaming_club.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.m_v_puneeth.puni_gaming_club.entities.Transaction;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
List<Transaction> findTransactionByMemberId(int Member_id);
}
