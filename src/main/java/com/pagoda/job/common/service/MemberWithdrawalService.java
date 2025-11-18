package com.pagoda.job.common.service;

import com.pagoda.job.common.config.ApiConfig;
import com.pagoda.job.common.model.ApiResponseVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberWithdrawalService {
    
    private final ApiConfig apiConfig;
    private final RestTemplate restTemplate;
    
    /**
     * 회원탈퇴 API 호출
     * @param memberId 탈퇴할 회원 ID
     * @return API 응답 결과
     */
    public ApiResponseVo withdrawMember(String memberId) {
        try {
            String url = apiConfig.getWithdrawalUrl(memberId);
            log.info("회원탈퇴 API 호출 URL: {} (memberId: {})", url, memberId);
            if (url == null || url.trim().isEmpty()) {
                log.warn("[경고] 회원탈퇴 API URL이 null 또는 빈 값입니다! application-*.yml 설정을 확인하세요.");
            }
            
            HttpHeaders headers = new HttpHeaders();
            headers.set("Content-Type", "application/json");
            
            HttpEntity<String> entity = new HttpEntity<>(headers);
            
            ResponseEntity<ApiResponseVo> response = restTemplate.exchange(
                url,
                HttpMethod.DELETE,
                entity,
                ApiResponseVo.class
            );
            
            log.info("회원탈퇴 API 응답: {}", response.getBody());
            return response.getBody();
            
        } catch (Exception e) {
            log.error("회원탈퇴 API 호출 중 오류 발생: {}", e.getMessage(), e);
            return ApiResponseVo.error(e.getMessage());
        }
    }
} 