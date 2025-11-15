package com.example.board.config;

import com.example.board.sec.LoginFailureH;
import com.example.board.sec.LoginSucessH;
import com.example.board.sec.auth.CustomOAuth2UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
    @Autowired CustomOAuth2UserService customOAuth2UserService;

    @Bean
    public LoginSucessH successHandler() {
        return new LoginSucessH();
    }

    @Bean
    public LoginFailureH failureHandler() {
        return new LoginFailureH();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable() //CSRF 설정 해제(CSRF(Cross-Site Request Forgery) - 사이트 간 요청 위조)
                .authorizeRequests() //URI 권한을 부여하기 위한 시작 메소드
                .antMatchers("/user/**").authenticated() //인증 설정
                .antMatchers("/admin/**").access("hasRole('ROLE_ADMIN')") //특정 ROLE만 인증 설정
                .anyRequest().permitAll() //기타 URI는 인가 허용
                .and()
                .formLogin()
                .loginPage("/login") //로그인 페이지 설정
                .usernameParameter("email") //id 파라메터
                .passwordParameter("pw") //pw 파라메터
                .loginProcessingUrl("/loginProc") //로그인 처리 uri (post)
                .successHandler(successHandler()) // 성공시 요청을 처리할 핸들러
                .failureHandler(failureHandler()) // 실패시 요청을 처리할 핸들러
                .and()
                .logout()
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout")) // 로그아웃 URL
                .logoutSuccessUrl("/login") // 성공시 리턴 URL
                .invalidateHttpSession(true) // 인증정보를 지우하고 세션을 무효화
                .permitAll()
                .and()
                .oauth2Login()
                .loginPage("/login")
                .successHandler(successHandler())
                .userInfoEndpoint()
                .userService(customOAuth2UserService);
        return http.build();
    }

    @Bean PasswordEncoder encryptPassword() {
        return new BCryptPasswordEncoder();
    }
}
