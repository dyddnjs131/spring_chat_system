package com.example.board.mail;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class MailController {

    private final MailService mailService;

    @GetMapping("/auth/{token}")
    public ResponseEntity<String> verifyAccount(@PathVariable String token) {
        mailService.verifyAccount(token);
        return new ResponseEntity<>("계정 활성화가 성공적으로 되었습니다.", HttpStatus.OK);
    }
}
