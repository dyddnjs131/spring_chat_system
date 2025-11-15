package com.example.board.sec.auth.userinfo;

import com.example.board.entity.Provider;

import java.util.Map;

public interface OAuth2UserInfo {
    Map<String, Object> getAttributes();
    String getProviderId(); //Provider에서 제공하는 고유 키 값
    Provider getProvider(); //Role.PROVIDER_NAVER
    String getEmail(); //이메일
    String getNick(); //닉네임
    String getProfilePic(); //프로필 이미지
}
