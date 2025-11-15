package com.example.board.service.chat;


import com.example.board.dto.chat.CheckRequest;
import com.example.board.dto.chat.CheckResponse;
import com.example.board.dto.chat.Response;
import com.example.board.entity.Member;
import com.example.board.entity.chat.Chat;
import com.example.board.entity.chat.ChatConfigEntity;
import com.example.board.entity.chat.ChatRoom;
import com.example.board.exception.AppException;
import com.example.board.exception.ErrorCode;
import com.example.board.repository.MemberRepository;
import com.example.board.repository.chat.ChatConfigRepository;
import com.example.board.repository.chat.ChatRepository;
import com.example.board.repository.chat.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class ChatConfigService {
    private final ChatConfigRepository chatConfigRepository;
    private final ChatRoomRepository chatRoomRepository;
    private final MemberRepository memberRepository;
    private final ChatRepository chatRepository;
    //읽었던 내용까지 저장하는 로직

    @Transactional
    public Response checkSave(CheckRequest checkRequest){


        Long roomId = checkRequest.getRoomId();
        String userName = checkRequest.getUserName();
        ChatRoom chatRoom = chatRoomRepository.findByRoomId(roomId).orElseThrow(()->new AppException(
                ErrorCode.DB_ERROR,ErrorCode.DB_ERROR.getMessage()));
        Member member = memberRepository.findByName(userName).orElseThrow(()->new AppException(ErrorCode.USERID_NOT_FOUND,ErrorCode.USERID_NOT_FOUND.getMessage()));

        if(chatConfigRepository.existsByMemberAndChatRoom(member,chatRoom)){
            ChatConfigEntity chatConfigEntity = chatConfigRepository.findByMemberAndChatRoom(member,chatRoom).orElseThrow(()->new AppException(ErrorCode.DB_ERROR,ErrorCode.DB_ERROR.getMessage()));
            chatConfigEntity.setTime();
            return Response.success(chatConfigEntity.getConfigTime());
        }else{
            ChatConfigEntity chatConfigEntity = ChatConfigEntity.builder().member(member).chatRoom(chatRoom).configTime(LocalDateTime.now()).build();
            chatConfigRepository.save(chatConfigEntity);
            return Response.success(chatConfigEntity.getConfigTime());
        }
    }

    public Response checkRead(Long roomId, String userName){
        ChatRoom chatRoom = chatRoomRepository.findByRoomId(roomId).orElseThrow(()->new AppException(ErrorCode.DB_ERROR,ErrorCode.DB_ERROR.getMessage()));
        Member member = memberRepository.findByName(userName).orElseThrow(()->new AppException(ErrorCode.USERID_NOT_FOUND,ErrorCode.USERID_NOT_FOUND.getMessage()));
        int index = 0;
        if(chatConfigRepository.existsByMemberAndChatRoom(member,chatRoom)){
            ChatConfigEntity check = chatConfigRepository.findByMemberAndChatRoom(member,chatRoom).orElseThrow(()->new AppException(ErrorCode.DB_ERROR,ErrorCode.DB_ERROR.getMessage()));
            List<Chat> chats = chatRepository.findByChatRoom(chatRoom);
            for(Chat chat : chats){
                if(chat.getRegDate().isBefore(check.getConfigTime())){
                    index++;
                }
            }
            return Response.success(CheckResponse.builder().index(index).build());
        }else{
            return Response.success(CheckResponse.builder().index(index).build());
        }

    }

}
