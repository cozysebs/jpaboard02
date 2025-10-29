package com.lys.jpaboard02.controller;

import com.lys.jpaboard02.dto.SampleDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleRestController {

    @GetMapping("/test")
    public String test(){
        return "test";
    }

    @GetMapping("test2")
    public SampleDTO test2(){
        SampleDTO dto = SampleDTO.builder()
                .id(1L)
                .name("test")
                .age(26)
                .address("부산")
                .build();
        return dto;
    }
}
