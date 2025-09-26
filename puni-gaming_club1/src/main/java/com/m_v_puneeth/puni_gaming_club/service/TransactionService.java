package com.m_v_puneeth.puni_gaming_club.service;

import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.m_v_puneeth.puni_gaming_club.Dtos.PlayGameDto;
import com.m_v_puneeth.puni_gaming_club.entities.Game;
import com.m_v_puneeth.puni_gaming_club.entities.Member;
import com.m_v_puneeth.puni_gaming_club.entities.Transaction;
import com.m_v_puneeth.puni_gaming_club.repository.GameRepository;
import com.m_v_puneeth.puni_gaming_club.repository.MemberRepository;
import com.m_v_puneeth.puni_gaming_club.repository.TransactionRepository;

@Service
public class TransactionService {
@Autowired TransactionRepository transactionRepository;
@Autowired MemberRepository memberRepository;
@Autowired GameRepository gameRepository;

public Transaction playGame(PlayGameDto gameDto) {
	Member member = memberRepository.findById(gameDto.getMember_id()).get();
	Game game = gameRepository.findById(gameDto.getGame_id()).get();
	Transaction transaction = new Transaction();
	transaction.setMember(member);
	transaction.setGame(game);
	transaction.setAmount(game.getAmount());
	transaction.setDate(LocalDateTime.now());
	transactionRepository.save(transaction);
	
	member.setBalance(member.getBalance() - game.getAmount());
	memberRepository.save(member);
	
	return transaction;
	
}
}
