package com.ApsPrevoyance.TestApsPrevoyance;

import com.ApsPrevoyance.TestApsPrevoyance.entity.Member;
import com.ApsPrevoyance.TestApsPrevoyance.repository.MemberRepository;
import com.ApsPrevoyance.TestApsPrevoyance.service.MemberService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MemberTest {

    @Mock
    MemberRepository memberRepository;

    @InjectMocks
    MemberService memberService;

    @Test
    public void createMember()
    {

        Member newMember = new Member("Bob","BobNom");
        when(memberRepository.save(any(Member.class))).thenReturn(newMember);

        Member memberResponse = memberService.CreateMember(newMember);

        Assertions.assertNotNull(memberResponse);

        assertEquals("Bob",memberResponse.getFirstName());
        assertEquals("BobNom",memberResponse.getLastName());

        verify(memberRepository).save(any(Member.class));


    }

    @Test
    public void updateMember()
    {
        Member newMember = new Member("Bob","BobNom");
        Member updatedMember = new Member("Bob2","BobNom2");
        when(memberRepository.findById(1L)).thenReturn(Optional.of(newMember));
        when(memberRepository.save(any(Member.class))).thenAnswer(i -> i.getArgument(0));
        Member memberResponse= memberService.updateMember(updatedMember,1L);

        assertEquals("Bob2",memberResponse.getFirstName());
        assertEquals("BobNom2",memberResponse.getLastName());

        verify(memberRepository).findById(1L);
        verify(memberRepository).save(any(Member.class));

    }

    @Test
    public void deleteMember()
    {
        when(memberRepository.existsById(1L)).thenReturn(true);

        memberService.deleteById(1L);
        verify(memberRepository).existsById(1L);
        verify(memberRepository).deleteById(1L);

    }

    @Test
    public void findMemberById()
    {
        Member member = new Member("Bob","BobNom");
        when(memberRepository.findById(1L)).thenReturn(Optional.of(member));
        Member findMember = memberService.findById(1L);
        assertEquals(member,findMember);
        verify(memberRepository).findById(1L);
    }

    @Test
    public void findAllMembers()
    {
        Member member1 = new Member("Bob","BobNom");
        Member member2 = new Member("Bob2","BobNom2");
        List<Member> members = List.of(member1,member2);

        when(memberRepository.findAll()).thenReturn(members);

        List<Member> response = memberService.findAll();
        assertEquals(response,members);
        assertEquals("Bob", response.get(0).getFirstName());
        assertEquals("BobNom", response.get(0).getLastName());
        assertEquals("Bob2", response.get(1).getFirstName());
        assertEquals("BobNom2", response.get(1).getLastName());
        verify(memberRepository).findAll();


    }
}
