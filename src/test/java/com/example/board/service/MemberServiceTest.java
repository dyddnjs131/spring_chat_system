package com.example.board.service;

import com.example.board.dto.BoardDTO;
import com.example.board.dto.MemberDTO;
import com.example.board.dto.PageRequestDTO;
import com.example.board.dto.PageResultDTO;
import com.example.board.entity.Board;
import com.example.board.entity.Provider;
import com.example.board.entity.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.stream.IntStream;

@SpringBootTest
public class MemberServiceTest {

    @Autowired MemberService memberService;

    @Test
    @Rollback(value = false)
    public void registerTest(){
        MemberDTO dto = MemberDTO.builder()
                .email("test@gmail.com")
                .name("test")
                .pw("1234")
                .build();
        memberService.register(dto, Role.ROLE_USER, Provider.PROVIDER_LOCAL);
    }

    @Test
    public void insertMember() {
        IntStream.rangeClosed(1, 10).forEach(i -> {
            MemberDTO dto = MemberDTO.builder().email("user" + i + "@gmail.com")
                    .name("user" + i)
                    .pw("user" + i)
                    .build();
            memberService.register(dto, Role.ROLE_USER, Provider.PROVIDER_LOCAL);
        });
    }

    @Test
    public void insertAdminMember() {
        MemberDTO member = MemberDTO.builder().email("admin@gmail.com")
                .name("admin")
                .pw("admin")
                .build();
        memberService.register(member, Role.ROLE_ADMIN, Provider.PROVIDER_LOCAL);
    }

    @Test
    public void insertSnsMember() {
        MemberDTO dto = MemberDTO.builder().email("sns2@gmail.com")
                .name("sns2")
                .pw("1234")
                .build();
        memberService.register(dto, Role.ROLE_USER, Provider.PROVIDER_LOCAL);
    }
}
