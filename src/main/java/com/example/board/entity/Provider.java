package com.example.board.entity;

public enum Provider {
    PROVIDER_LOCAL("PROVIDER_LOCAL"),
    PROVIDER_NAVER("PROVIDER_NAVER"),
    PROVIDER_KAKAO("PROVIDER_KAKAO");

    private String provier;

    Provider(String provier){
        this.provier = provier;
    }

    public String value(){
        return provier;
    }
}
