package com.m_v_puneeth.puni_gaming_club.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.m_v_puneeth.puni_gaming_club.entities.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member,Integer> {
Member findMemberByPhone(String phone);
}
