package com.m_v_puneeth.puni_gaming_club.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.m_v_puneeth.puni_gaming_club.Dtos.DoRechargeDto;
import com.m_v_puneeth.puni_gaming_club.entities.Collection;
import com.m_v_puneeth.puni_gaming_club.entities.Member;
import com.m_v_puneeth.puni_gaming_club.entities.Recharge;
import com.m_v_puneeth.puni_gaming_club.repository.CollectionRepository;
import com.m_v_puneeth.puni_gaming_club.repository.MemberRepository;
import com.m_v_puneeth.puni_gaming_club.repository.RechargeRepository;

@Service
public class RechargeService {
	@Autowired private RechargeRepository rechargeRepository;
	@Autowired private MemberRepository memberRepository;
	@Autowired private CollectionRepository collectionRepository;
	public Recharge doRecharge(DoRechargeDto rechargeDto) {
		Member member = memberRepository.findById(rechargeDto.getMember_id()).get();
		
		Recharge recharge = new Recharge();
		recharge.setMember(member);
		recharge.setDate_Time(LocalDateTime.now());
		recharge.setAmount(rechargeDto.getAmount());
		rechargeRepository.save(recharge);
		
		member.setBalance(rechargeDto.getAmount());
		memberRepository.save(member);
		
		Optional<Collection> collectionOptional = collectionRepository.findCollectionByDate(LocalDate.now());
		if(collectionOptional.isPresent()) {
			Collection collection = collectionOptional.get();
			collection.setAmount(collection.getAmount() + rechargeDto.getAmount());
			collectionRepository.save(collection);
		}else {
			Collection collection = new Collection();
			collection.setDate(LocalDate.now());
			collection.setAmount(rechargeDto.getAmount());
			collectionRepository.save(collection);
		}
		
		return recharge;
	}

}
