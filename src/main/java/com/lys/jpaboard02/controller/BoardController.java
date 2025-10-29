package com.lys.jpaboard02.controller;

import com.lys.jpaboard02.dto.BoardDTO;
import com.lys.jpaboard02.dto.BoardListReplyCountDTO;
import com.lys.jpaboard02.dto.PageRequestDTO;
import com.lys.jpaboard02.dto.PageResponseDTO;
import com.lys.jpaboard02.service.BoardService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Log4j2
@RequestMapping("/board")
public class BoardController {
    @Autowired
    BoardService boardService;

    @GetMapping("register")
    public void registerGet(){
        log.info("registerGet");
    }

    @PostMapping("register")
    public String registerPost(BoardDTO boardDTO){
        log.info("registerPost");
        Long bno = boardService.insertBoard(boardDTO);
        if(bno != null){
            log.info("board insert success: bno="+bno);
            return "redirect:/board/list";
        } else{
            log.info("board insert fail");
            return "redirect:/board/register";
        }
    }

    @GetMapping("list")
    public void replyCountList(PageRequestDTO pageRequestDTO, Model model){
        PageResponseDTO<BoardListReplyCountDTO> responseDTO = boardService
                .getListReplyCount(pageRequestDTO);
        model.addAttribute("responseDTO", responseDTO);
        model.addAttribute("pageRequestDTO", pageRequestDTO);
    }

    //@GetMapping("list")
    public void list(PageRequestDTO pageRequestDTO, Model model){
        PageResponseDTO<BoardDTO> responseDTO = boardService.getList(pageRequestDTO);
        model.addAttribute("responseDTO", responseDTO);
        model.addAttribute("pageRequestDTO", pageRequestDTO);
    }

    @GetMapping({"read", "modify"})
    public void readBoard(Long bno, Integer mode, PageRequestDTO pageRequestDTO, Model model){
        log.info("readBoard");
        model.addAttribute("pageRequestDTO", pageRequestDTO);
        model.addAttribute("board", boardService.findBoardById(bno,mode));
    }

    @PostMapping("modify")
    public String modifyBoard(BoardDTO boardDTO, RedirectAttributes redirectAttributes){
        log.info("modifyBoard");
        boardService.updateBoard(boardDTO);
        redirectAttributes.addAttribute("bno", boardDTO.getBno());
        redirectAttributes.addAttribute("mode", 1);
        return "redirect:/board/read?bno="+boardDTO.getBno();
    }

    @GetMapping("remove")
    public String removeBoard(Long bno){
        boardService.deleteBoard(bno);
        return "redirect:/board/list";
    }
}















