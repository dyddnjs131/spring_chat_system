package com.example.board.sec.auth;

import com.example.board.entity.Member;
import com.example.board.entity.Role;
import com.example.board.repository.MemberRepository;
import com.example.board.sec.MemberDetails;
import com.example.board.sec.auth.userinfo.KakaoUserInfo;
import com.example.board.sec.auth.userinfo.NaverUserInfo;
import com.example.board.sec.auth.userinfo.OAuth2UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired private MemberRepository memberRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws
            OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        OAuth2UserInfo oAuth2UserInfo = null;
        //Provider 이름 조회
        String provider = userRequest.getClientRegistration().getRegistrationId();

        //추가 확장
        if(provider.equals("naver")){
            oAuth2UserInfo = new NaverUserInfo(oAuth2User.getAttributes());
        } else if(provider.equals("kakao")){
            oAuth2UserInfo = new KakaoUserInfo(oAuth2User.getAttributes());
        }

        Optional<Member> optionalMember = null;
        String email = oAuth2UserInfo.getEmail();
        String providerId = oAuth2UserInfo.getProviderId();
        if(email!=null){
            optionalMember = memberRepository.findById(email);
        }else if(providerId!=null){
            optionalMember = memberRepository.findByProviderId(providerId);
            email = providerId + "@snsUser.com";
        }

        if(optionalMember == null)
            throw new UsernameNotFoundException(null);

        Member member = null;
        //DB에 없는 사용자라면 회원가입처리
        if(optionalMember.isPresent()==false){
            member = Member.builder()
                    .email(email)
                    .name(oAuth2UserInfo.getNick())
                    .nick(oAuth2UserInfo.getNick())
                    .profilePic(oAuth2UserInfo.getProfilePic())
                    .role(Role.ROLE_USER)
                    .providerId(oAuth2UserInfo.getProviderId())
                    .provider(oAuth2UserInfo.getProvider())
                    .enabled(true) //이메일 인증
                    .build();
            memberRepository.save(member);
        }else{
            member = optionalMember.get();
        }

        return new MemberDetails(member, oAuth2UserInfo);
    }
}
