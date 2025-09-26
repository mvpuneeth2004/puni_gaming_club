package com.m_v_puneeth.puni_gaming_club.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.m_v_puneeth.puni_gaming_club.Dtos.PlayGameDto;
import com.m_v_puneeth.puni_gaming_club.entities.Transaction;
import com.m_v_puneeth.puni_gaming_club.service.TransactionService;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
@Autowired TransactionService transactionService;

@PostMapping("/play")
public Transaction playGame(@RequestBody PlayGameDto gameDto) {
	return transactionService.playGame(gameDto);
}
	
}
