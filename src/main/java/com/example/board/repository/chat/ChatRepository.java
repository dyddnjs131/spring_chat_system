package com.example.board.repository.chat;


import com.example.board.entity.chat.Chat;
import com.example.board.entity.chat.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatRepository extends JpaRepository<Chat,Long> {
    List<Chat> findByChatRoom(ChatRoom chatRoom);
}

