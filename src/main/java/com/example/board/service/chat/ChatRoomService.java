package com.example.board.service.chat;

import com.example.board.dto.MemberDTO;
import com.example.board.dto.chat.ChatRoomDTO;
import com.example.board.entity.Member;
import com.example.board.entity.chat.ChatRoom;
import com.example.board.exception.AppException;
import com.example.board.exception.ErrorCode;
import com.example.board.repository.MemberRepository;
import com.example.board.repository.chat.ChatConfigRepository;
import com.example.board.repository.chat.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatRoomService {
    private final ChatRoomRepository chatRoomRepository;
    private final ChatConfigRepository chatConfigRepository;
    private final MemberRepository memberRepository;
    public List<ChatRoomDTO> findAllRooms(){
        List<ChatRoom> result = chatRoomRepository.findAll();
        List<ChatRoomDTO> list =  ChatRoomDTO.createList(result);
        return list;
    }

    public List<ChatRoom> findBy(String userName){
        Member member = memberRepository.findByName(userName).orElseThrow(()->new AppException(
                ErrorCode.USERID_NOT_FOUND,ErrorCode.USERID_NOT_FOUND.getMessage()));
        List<ChatRoom> list = member.getChatRooms();
        return list;
    }


    @Transactional
    public ChatRoomDTO findRoomById(Long id){
        ChatRoom chatRoom = chatRoomRepository.findByRoomId(id).orElseThrow(()->new AppException(ErrorCode.DB_ERROR,""));
        ChatRoomDTO chatRoomDTO = ChatRoomDTO.builder()
                .roomId(chatRoom.getRoomId())
                .name(chatRoom.getName())
                .userCount(chatRoom.getChatConfigEntities().size())
                .build();
        return chatRoomDTO;
    }

    @Transactional
    public ChatRoom createChatRoomDTO(ChatRoomDTO chatRoomDTO, String userName){
        Member member = memberRepository.findByName(userName).orElseThrow(()->new AppException(ErrorCode.USERID_NOT_FOUND,ErrorCode.USERID_NOT_FOUND.getMessage()));

        ChatRoom chatRoom = chatRoomDTO.of(member);
        ChatRoom savedRoom = chatRoomRepository.save(chatRoom);
        return savedRoom;
    }

    public List<MemberDTO> findJoinMember(Long roomId) {
        Optional<List<Member>> optionalMemberList = chatConfigRepository.findJoinMember(roomId);
        if(optionalMemberList.isPresent()) {
            List<Member> memberList = optionalMemberList.get();
            List<MemberDTO> memberDTOList = memberList.stream().map(m -> MemberDTO.builder()
                    .name(m.getName())
                    .email(m.getEmail()).build())
            .collect(Collectors.toList());
            return memberDTOList;
        }
        return null;
    }
}
