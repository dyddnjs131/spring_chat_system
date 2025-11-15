package com.example.board.service;

import com.example.board.dto.MemberDTO;
import com.example.board.entity.Member;
import com.example.board.entity.Provider;
import com.example.board.entity.Role;
import com.example.board.mail.MailContentBuilder;
import com.example.board.mail.MailSendDTO;
import com.example.board.mail.MailService;
import com.example.board.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor //lombok 의존성 자동주입
public class MemberServiceImpl implements MemberService{

    private final MemberRepository memberRepository;
    // PW 암호화
    private final PasswordEncoder passwordEncoder;

    //이메일 인증
    @Autowired MailService mailService;
    @Autowired MailContentBuilder mailContentBuilder;
    
    @Override public String register(MemberDTO dto, Role role, Provider provider) {
        //이메일 중복 예외처리
        if(memberRepository.findById(dto.getEmail()).isPresent()){
            return null;
        }
        //PW 암호화
        dto.setPw(passwordEncoder.encode(dto.getPw()));
        //신규 등록
        Member member = dtoToEntity(dto);
        member.setRole(role); //일반유저
        member.setProvider(provider);
        member.setEnabled(false);     //이메일 인증
        member = memberRepository.save(member);

        sendEmailAuthentication(member.getEmail());

        return member.getEmail();
    }

    //이메일 인증
    private void sendEmailAuthentication(String email) {
        String link = "http://localhost:8080/api/v1/auth/" + email;
        String message = mailContentBuilder.build(link);
        MailSendDTO
                mailSendDTO = new MailSendDTO(email, "회원가입 인증 메일 입니다.", message);

        mailService.sendMail(mailSendDTO);
    }

    @Override public MemberDTO login(MemberDTO dto) {

        Optional<Member> optionalMember = memberRepository.findByEmailAndPw(dto.getEmail(), dto.getPw());
        if(optionalMember.isPresent()){
            return entityToDto(optionalMember.get());
        }
        return null;
    }
}
