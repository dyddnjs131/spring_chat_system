package com.example.board.sec.auth.userinfo;

import com.example.board.entity.Provider;

import java.util.Map;

public class KakaoUserInfo implements OAuth2UserInfo {

    private String id;
    private Map<String, Object> attributes;
    private Map<String, Object> profile;

    public KakaoUserInfo(Map<String, Object> attributes) {
        this.id = attributes.get("id").toString();
        this.attributes = (Map<String, Object>) attributes.get("kakao_account");
        this.profile = (Map<String, Object>)attributes.get("properties");
    }

    @Override
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    @Override
    public String getProviderId() {
        return this.id;
    }

    @Override
    public Provider getProvider() {
        return Provider.PROVIDER_KAKAO;
    }

    @Override
    public String getEmail() {
        return attributes.get("email")!=null?attributes.get("email").toString():null;
    }


    @Override public String getNick() {
        return profile.get("nickname").toString();
    }

    @Override public String getProfilePic() {
        return profile.get("thumbnail_image").toString();
    }
}
