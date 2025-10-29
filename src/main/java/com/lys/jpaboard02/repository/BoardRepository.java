package com.lys.jpaboard02.repository;

import com.lys.jpaboard02.domain.Board;
import com.lys.jpaboard02.repository.search.BoardSearch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<Board,Long>, BoardSearch{
}
