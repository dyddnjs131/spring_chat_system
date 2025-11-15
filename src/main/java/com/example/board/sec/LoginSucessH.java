package com.example.board.sec;

import com.example.board.dto.MemberDTO;
import com.example.board.entity.Role;
import com.example.board.service.MemberService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class LoginSucessH implements AuthenticationSuccessHandler {

    @Autowired MemberService memberService;

    //private final RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {
        log.info("onAuthenticationSuccess");

        MemberDetails memberDetails = (MemberDetails) authentication.getPrincipal();
        if (memberDetails == null) {
            response.sendRedirect("/login");
        } else {
            //세션에 사용자 정보
            MemberDTO memberDTO = memberService.entityToDto(memberDetails.getMember());
            HttpSession httpSession = request.getSession();
            httpSession.setAttribute("member", memberDTO);

            List<String> roleNames = new ArrayList<>();
            memberDetails.getAuthorities().forEach(authority -> {
                roleNames.add(authority.getAuthority());
            });
            if(roleNames.contains(Role.ROLE_ADMIN.value())){
                response.sendRedirect("/admin/main"); //관리자 페이지
            }else if(roleNames.contains(Role.ROLE_USER.value())){
                response.sendRedirect("/list"); //사용자 페이지
            }else{
                response.sendRedirect("/list");
            }
        }
    }
}
