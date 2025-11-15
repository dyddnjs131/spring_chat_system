package com.example.board.sec;

import com.example.board.entity.Member;
import com.example.board.sec.auth.userinfo.OAuth2UserInfo;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

@Data
public class MemberDetails implements UserDetails, OAuth2User {

    private final Member member;
    //OAuth2UserInfo 멤버 변수
    private OAuth2UserInfo oAuth2UserInfo;

    public MemberDetails (Member member){
        this.member = member;
    }

    // [OAuth2 ******************************
    //OAuth2 로그인 시 사용할 생성자
    public MemberDetails(Member member, OAuth2UserInfo oAuth2UserInfo) {
        this.member = member;
        this.oAuth2UserInfo = oAuth2UserInfo;
    }
    //Auth2User 인터페이스 메소드
    @Override public Map<String, Object> getAttributes() {
        return oAuth2UserInfo.getAttributes();
    }
    //Auth2User 인터페이스 메소드
    @Override public String getName() {
        return oAuth2UserInfo.getProviderId();
    }
    // ]OAuth2 ******************************

    @Override public Collection<? extends GrantedAuthority> getAuthorities() {
        Collection<GrantedAuthority> collectors = new ArrayList<>();
        collectors.add(new SimpleGrantedAuthority(member.getRole().value()));
        return collectors;
    }

    @Override public String getPassword() {
        return member.getPw();
    }

    @Override public String getUsername() {
        return member.getEmail();
    }

    //계정이 만료되지 않았는지 리턴 (true: 만료 안됨)
    @Override
    public boolean isAccountNonExpired() { return true; }

    //계정이 잠겨있는지 않았는지 리턴. (true: 잠기지 않음)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    //비밀번호가 만료되지 않았는지 리턴한다. (true: 만료 안됨)
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    //계정이 활성화(사용가능)인지 리턴 (true: 활성화)
    @Override
    public boolean isEnabled() {
        //return true;
        return member.isEnabled();
    }
}
