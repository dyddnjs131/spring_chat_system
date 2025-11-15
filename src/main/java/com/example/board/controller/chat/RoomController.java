package com.example.board.controller.chat;

import com.example.board.dto.chat.ChatRoomDTO;
import com.example.board.entity.chat.ChatRoom;
import com.example.board.exception.AppException;
import com.example.board.exception.ErrorCode;
import com.example.board.repository.chat.ChatRoomRepository;
import com.example.board.sec.MemberDetails;
import com.example.board.service.chat.ChatRoomService;
import com.example.board.service.chat.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping(value = "/chat")
@Log4j2
public class RoomController {
    private final ChatRoomRepository chatRoomRepository;

    private final ChatRoomService chatRoomService;
    private final ChatService chatService;

    //채팅방 목록 조회
    @GetMapping(value = "/rooms")
    public String rooms(Model model, @AuthenticationPrincipal
            MemberDetails memberDetails){
        log.info("# All Chat Rooms");
        if(memberDetails==null){
            return "redirect:/login";
        }
        model.addAttribute("list",chatRoomService.findAllRooms());
        return "chat/rooms";
    }

    //채팅방 개설
    @PostMapping(value = "/room")
    public String create(ChatRoomDTO chatRoomDTO, RedirectAttributes rttr, @AuthenticationPrincipal
            MemberDetails memberDetails){
        log.info("# Create Chat Room , name: " + chatRoomDTO.getName());
        if(memberDetails==null){
            return "redirect:/login";
        }
        rttr.addFlashAttribute("roomName", chatRoomService.createChatRoomDTO(chatRoomDTO, memberDetails.getUsername()));
        return "redirect:/chat/rooms";
    }

    //채팅방 조회
    @GetMapping("/room")
    public String getRoom(Long roomId, Long crewId, Model model){
        log.info("# get Chat Room, roomID : " + roomId);
        model.addAttribute("crewId",crewId);
        ChatRoomDTO chatRoomDTO = chatRoomService.findRoomById(roomId);
        model.addAttribute("room", chatRoomDTO);
        model.addAttribute("list", chatRoomService.findAllRooms());

        Optional<ChatRoom> chatRoomOptional = chatRoomRepository.findByRoomId(roomId);
        if(chatRoomOptional.isEmpty()){
            throw new AppException(ErrorCode.DB_ERROR, ErrorCode.DB_ERROR.getMessage());
        }

        return "chat/room";
    }


}
