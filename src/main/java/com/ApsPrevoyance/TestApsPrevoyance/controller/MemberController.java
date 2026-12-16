package com.ApsPrevoyance.TestApsPrevoyance.controller;

import com.ApsPrevoyance.TestApsPrevoyance.entity.Member;
import com.ApsPrevoyance.TestApsPrevoyance.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public ResponseEntity<Member> createMember(@Valid @RequestBody Member member){
        Member memberResponse = memberService.CreateMember(member);
        return ResponseEntity.status(HttpStatus.CREATED).body(memberResponse);
    }

    @GetMapping
    public ResponseEntity<List<Member>> findAll(){
        List<Member> memberResponse = memberService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(memberResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Member> searchById(@PathVariable Long id){
        Member memberResponse = memberService.findById(id);
        return ResponseEntity.ok(memberResponse);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id, @Valid @RequestBody Member member){
        Member memberResponse = memberService.updateMember(member,id);
        return ResponseEntity.status(HttpStatus.OK).body(memberResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Member> delete(@PathVariable Long id) {
        memberService.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }


}
