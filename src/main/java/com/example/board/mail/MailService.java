package com.example.board.mail;

import com.example.board.entity.Member;
import com.example.board.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class MailService {
    private final JavaMailSender mailSender;
    private final MemberRepository memberRepository;

    @Value("${email.send}")
    private String fromAddress;

    public boolean sendMail(MailSendDTO mailSendDTO) {
        MimeMessagePreparator messagePreparator = mimeMessage -> {
            MimeMessageHelper
                    messageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
            messageHelper.setFrom(fromAddress);
            messageHelper.setTo(mailSendDTO.getAddress());
            messageHelper.setSubject(mailSendDTO.getSubject());
            messageHelper.setText(mailSendDTO.getText(), true);
        };

        log.info("전송 메일주소 : {} -> {}", fromAddress, mailSendDTO.getAddress());
        mailSender.send(messagePreparator);

        return true;
    }

    public void verifyAccount(String email) {
        Optional<Member> memberOptional = memberRepository.findById(email);
        memberOptional.orElseThrow(() -> new IllegalArgumentException("이메일 인증 실패"));

        Member member = memberOptional.get();
        member.setEnabled(true);
        memberRepository.save(member);
    }
}
