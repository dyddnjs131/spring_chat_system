package com.example.board.entity;

import com.example.board.entity.chat.ChatConfigEntity;
import com.example.board.entity.chat.ChatRoom;
import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"boardList", "chatRooms", "chatConfigEntities"})
public class Member extends BaseEntity{
    @Id
    private String email;
    private String name;
    private String pw;
    @Enumerated(value = EnumType.STRING)
    private Role role;

    //sns 로그인 정보 추가
    @Enumerated(value = EnumType.STRING)
    private Provider provider;
    private String providerId;
    private String nick;
    private String profilePic;

    private boolean enabled;

    @Builder.Default
    @OneToMany(mappedBy = "member", cascade = {CascadeType.ALL})
    //@ToString.Exclude
    private List<Board> boardList = new ArrayList<>();

    @OneToMany(mappedBy = "member")
    private List<ChatRoom> chatRooms = new ArrayList<>();

    @OneToMany(mappedBy = "member")
    private List<ChatConfigEntity> chatConfigEntities = new ArrayList<>();
 }
