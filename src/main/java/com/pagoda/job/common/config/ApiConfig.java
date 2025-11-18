package com.pagoda.job.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "api.member.withdrawal")
public class ApiConfig {
    
    private String url;
    
    /**
     * 회원탈퇴 API URL 생성
     * @param memberId 탈퇴할 회원 ID
     * @return 완성된 API URL
     */
    public String getWithdrawalUrl(String memberId) {
        return url + "/" + memberId;
    }
} 