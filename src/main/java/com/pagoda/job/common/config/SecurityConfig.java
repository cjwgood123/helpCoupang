package com.pagoda.job.common.config;
import com.pagoda.job.common.interceptor.CustomAuthenticationEntryPoint;
import com.pagoda.job.common.util.SHA512PasswordEncoder;
import com.pagoda.job.user.mapper.UserMapper;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final UserMapper userMapper;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.ignoringRequestMatchers("/adm/**"))
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/adm/auth/login", "/adm/auth/login-auto", "/adm/auth/login-process", "/adm/auth/logout").permitAll()
                        .anyRequest().permitAll()
                )
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(new CustomAuthenticationEntryPoint())
                )
                .authenticationProvider(authenticationProvider())
                .formLogin(form -> form
                        .loginPage("/")
                        .loginProcessingUrl("/ko/user/login")
                        .usernameParameter("aId")
                        .passwordParameter("encPwdNew")
                        .failureHandler((request, response, exception) -> {
                            System.out.println("Login Fail : err Log " + exception.getMessage());
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                        })
                        .successHandler((request, response, authentication) -> {
                            System.out.println("Login Success :) ");
                            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
                            HttpSession session = request.getSession();
                            
                            // 디버깅 로그 추가
                            System.out.println("=== Debug: Login Success Handler ===");
                            System.out.println("userDetails.getUsername(): " + userDetails.getUsername());
                            System.out.println("userDetails.getTrainerKey(): " + userDetails.getTrainerKey());
                            System.out.println("userDetails.isExistingUser(): " + userDetails.isExistingUser());
                            
                            //T_admin 의 A_ID
                            session.setAttribute("loginUsername", userDetails.getUsername());

                            //T_admin 과 T_FIELD_TRAINER_TMP 의 email
                            session.setAttribute("loginEmail", userDetails.getEmail());

                            //T_FIELD_TRAINER_TMP 의 trainer_nm 과  T_admin 의 nm
                            session.setAttribute("loginName", userDetails.getName());

                            //T_FIELD_TRAINER_TMP 의 trainerKey ***  (PK)  ***
                            session.setAttribute("userTrainerKey",  userDetails.getTrainerKey());

                            // 기존회원 여부 세션에 저장
                            session.setAttribute("isExistingUser", userDetails.isExistingUser());

                            response.setStatus(HttpServletResponse.SC_OK);
                            response.setHeader("Location", "/ko/main/home");
                            response.setContentType("application/json");
                            response.getWriter().write("{\"redirect\":\"/ko/main/home\"}");
                        }).permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/ko/user/logout")
                        .logoutSuccessUrl("/ko/main/home")
                        .logoutSuccessHandler((request, response, exception) -> {
                            response.setStatus(HttpServletResponse.SC_OK);
                            response.getWriter().flush();
                        })
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                );

        return http.build();
    }

    //SHA512 - 인코더 추가
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new SHA512PasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService()  {
        return new UserDetailsServiceImpl(userMapper);
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService());
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
}
