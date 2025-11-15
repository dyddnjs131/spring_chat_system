package com.example.board.controller.chat;

import com.example.board.dto.chat.ChatRoomDTO;
import com.example.board.dto.chat.Response;
import com.example.board.sec.MemberDetails;
import com.example.board.service.chat.ChatRoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/room")
@RequiredArgsConstructor
public class ChatRoomRestController {
    private final ChatRoomService chatRoomService;
    @PostMapping()
    public Response addRoom(@RequestBody ChatRoomDTO chatRoomDTO, @AuthenticationPrincipal
            MemberDetails memberDetails){
        chatRoomService.createChatRoomDTO(chatRoomDTO,memberDetails.getUsername());
        return Response.success("개설성공");
    }

    //멤버조회
    @GetMapping("/members/{roomId}")
    public Response findJoinMember(@PathVariable long roomId){
        log.info("findJoinMember roomId: "+ roomId);
        return Response.success(chatRoomService.findJoinMember(roomId));
    }
}
