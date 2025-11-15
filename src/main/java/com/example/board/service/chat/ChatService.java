package com.example.board.service.chat;

import com.example.board.dto.chat.ChatMessageDTO;
import com.example.board.dto.chat.Response;
import com.example.board.entity.chat.Chat;
import com.example.board.entity.chat.ChatRoom;
import com.example.board.exception.AppException;
import com.example.board.exception.ErrorCode;
import com.example.board.repository.chat.ChatRepository;
import com.example.board.repository.chat.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatRepository chatRepository;
    private final ChatRoomRepository chatRoomRepository;
    @Transactional
    public Response addChat(ChatMessageDTO chatMessageDTO){
        ChatRoom chatRoom = chatRoomRepository.findByRoomId(chatMessageDTO.getRoomId()).orElseThrow(()->new AppException(
                ErrorCode.DB_ERROR,""));
        Chat chater = chatRepository.save(chatMessageDTO.toChat(chatRoom));
        return Response.success(chater);
    }

    public List<ChatMessageDTO> listChat(Long id){
        ChatRoom chatRoom = chatRoomRepository.findByRoomId(id).orElseThrow(()->new AppException(ErrorCode.DB_ERROR,""));
        List<Chat> chats = chatRepository.findByChatRoom(chatRoom);
        List<ChatMessageDTO> list = new ArrayList<>();
        for(Chat chat : chats){
            ChatMessageDTO chatMessageDTO = ChatMessageDTO.builder().message(chat.getMessage())
                    .writer(chat.getWriter())
                    .name(chat.getName())
                    .createdAt(chat.getRegDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                    .build();
            list.add(chatMessageDTO);
        }
        return list;
    }
}
