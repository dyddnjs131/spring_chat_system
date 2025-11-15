package com.example.board.dto.chat;

import com.example.board.dto.MemberDTO;
import com.example.board.entity.Member;
import com.example.board.entity.chat.Chat;
import com.example.board.entity.chat.ChatRoom;
import lombok.*;

import java.util.List;


@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessageDTO {

    private Long roomId;
    private String writer;
    private String message;
    private String name;

    private String createdAt;
    private List<String> userList;
    private Integer state;

    public Chat toChat(ChatRoom chatRoom){
        return Chat.builder().message(message)
                .writer(writer)
                .chatRoom(chatRoom)
                .isChecked(false)
                .build();
    }

}
