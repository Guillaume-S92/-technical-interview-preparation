package com.ApsPrevoyance.TestApsPrevoyance.repository;

import com.ApsPrevoyance.TestApsPrevoyance.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member,Long> {
    Long id(Long id);
}
