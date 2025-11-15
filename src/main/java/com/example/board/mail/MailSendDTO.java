package com.example.board.mail;

import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@ToString
public class MailSendDTO {
    private String address;
    private String subject;
    private String text;
}
