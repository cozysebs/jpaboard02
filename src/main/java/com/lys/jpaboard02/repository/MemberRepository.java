package com.lys.jpaboard02.repository;

import com.lys.jpaboard02.domain.Member;
import com.lys.jpaboard02.repository.search.BoardSearch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
    Member findByUsername(String username);
}
