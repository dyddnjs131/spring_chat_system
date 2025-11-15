package com.example.board.dto.chat;


import com.example.board.entity.Member;
import com.example.board.entity.chat.ChatRoom;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class ChatRoomDTO {

    private Long roomId;
    private String name;
    @Builder.Default
    private int userCount =0;

    public static List<ChatRoomDTO> createList(List<ChatRoom> list){
        List<ChatRoomDTO> result = new ArrayList<>();
        for(ChatRoom chatRoom : list){
            result.add(ChatRoomDTO.builder().roomId(chatRoom.getRoomId())
                    .name(chatRoom.getName())
                    .build());
        }
        return result;
    }

    public ChatRoom of(Member member){
        return ChatRoom.builder().name(name).member(member).build();
    }

}
