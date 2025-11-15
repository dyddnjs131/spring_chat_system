package com.example.board.repository.chat;


import com.example.board.entity.Member;
import com.example.board.entity.chat.ChatConfigEntity;
import com.example.board.entity.chat.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ChatConfigRepository extends
        JpaRepository<ChatConfigEntity, Long> {
    Optional<ChatConfigEntity> findByMemberAndChatRoom(Member member, ChatRoom chatRoom);
    Boolean existsByMemberAndChatRoom(Member member,ChatRoom chatRoom);

    @Query("select con.member from ChatConfigEntity as con where con.chatRoom.roomId = :roomId")
    Optional<List<Member>> findJoinMember(@Param("roomId") Long roomId);
}
