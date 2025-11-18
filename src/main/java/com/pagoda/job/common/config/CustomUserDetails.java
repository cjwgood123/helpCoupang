package com.pagoda.job.common.config;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class CustomUserDetails extends User {
    private Long id;
    private String email;
    private String name; // ✅ 이름 추가
    private Long trainerKey;
    private boolean existingUser;

    // 생성자에 email 추가
    public CustomUserDetails(Long id, String username, String password, String email, String name, Long trainerKey, boolean existingUser,
                             Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
        this.id = id;
        this.email = email;
        this.name = name; // ✅ 이름 주입
        this.trainerKey = trainerKey;
        this.existingUser = existingUser;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
    public Long getTrainerKey() {
        return trainerKey;
    }

    public boolean isExistingUser() {
        return existingUser;
    }
}
