package com.ApsPrevoyance.TestApsPrevoyance.service;

import com.ApsPrevoyance.TestApsPrevoyance.entity.Member;
import com.ApsPrevoyance.TestApsPrevoyance.repository.MemberRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member findById(Long id) {
        Member member = memberRepository.findById(id).orElseThrow();
        return member;
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public Member CreateMember(Member member) {
        Member newMember= new Member();
        newMember.setFirstName(member.getFirstName());
        newMember.setLastName(member.getLastName());
        newMember.setEmail(member.getEmail());
        newMember.setCreationDate(LocalDateTime.now());

        return memberRepository.save(newMember);
    }

    public Member updateMember(Member updatedMember, Long id) {
        Member updated = this.findById(id);
        updated.setFirstName(updatedMember.getFirstName());
        updated.setLastName(updatedMember.getLastName());
        updated.setEmail(updatedMember.getEmail());
        updated.setCreationDate(LocalDateTime.now());
        return memberRepository.save(updated);
    }

    public void deleteById(Long id) {
        if(!memberRepository.existsById(id)){
        throw  new EntityNotFoundException("Member not found");
        }
        memberRepository.deleteById(id);
    }
}
