package com.lys.jpaboard02;

import com.lys.jpaboard02.domain.Board;
import com.lys.jpaboard02.domain.Member;
import com.lys.jpaboard02.domain.Reply;
import com.lys.jpaboard02.dto.BoardListReplyCountDTO;
import com.lys.jpaboard02.repository.BoardRepository;
import com.lys.jpaboard02.repository.MemberRepository;
import com.lys.jpaboard02.repository.ReplyRepository;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
@Log4j2
public class JpaBoardTest {
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private BoardRepository boardRepository;
    @Autowired
    private ReplyRepository replyRepository;

    @Test
    public void insertMember() {
        Member member = Member.builder()
                .name("Park")
                .password("123456")
                .username("admin2")
                .build();
        memberRepository.save(member);
    }

    @Test
    public void insertBoard(){
        Board board = Board.builder()
                .title("title111")
                .content("content111")
                .member(memberRepository.findByUsername("admin1"))
                .build();
        boardRepository.save(board);
    }

    @Test
    public void insertReply(){
        Member member = memberRepository.findByUsername("admin1");
        Board board = boardRepository.findById(6L).orElse(null);
        Reply reply = Reply.builder()
                .member(member)
                .board(board)
                .content("reply1")
                .build();
        replyRepository.save(reply);
    }

    @Test
    public void getReplyList(){
//        List<Reply> replies = replyRepository.findByBoardId(1L);
//        for(Reply reply : replies){
//            log.info(reply.toString());
//            //log.info(reply.getRno());
//            //log.info(reply.getContent());
//            //log.info(reply.getMember().getUsername());
//            //log.info(reply.getBoard().getBno());
//        }
    }

    @Test
    public void testSearchReplyCount(){
        String[] types= {"t","c", "w"};
        String keyword="title";
        Pageable pageable= PageRequest.of(0, 6, Sort.by("bno").descending());
        Page<BoardListReplyCountDTO> result = boardRepository.searchWithReplyCount(types,keyword,pageable);

        List<BoardListReplyCountDTO> list = result.getContent();
        for(BoardListReplyCountDTO dto:list){
            log.info(dto.toString());
        }
    }




}
