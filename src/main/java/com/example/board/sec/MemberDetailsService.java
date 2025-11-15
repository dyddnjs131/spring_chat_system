package com.example.board.sec;

import com.example.board.entity.Member;
import com.example.board.repository.MemberRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class MemberDetailsService implements UserDetailsService {

    @Autowired MemberRepository memberRepository;

    @Override public UserDetails loadUserByUsername(String id)
            throws UsernameNotFoundException {
        Optional<Member> optionalMember = memberRepository.findById(id);
        if(!optionalMember.isPresent()){
            throw new UsernameNotFoundException(id);
        }
        return new MemberDetails(optionalMember.get());
    }
}
