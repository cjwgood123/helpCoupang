package com.pagoda.job.common.model;

import lombok.Data;

@Data
public class ApiResponseVo {
    private int status;
    private String code;
    private String message;
    private Object result;
    private Object templates;
    private Object data;
    
    public static ApiResponseVo success() {
        ApiResponseVo response = new ApiResponseVo();
        response.setStatus(200);
        response.setCode("S");
        response.setMessage("탈퇴 처리가 완료되었습니다.");
        response.setResult(null);
        response.setTemplates(null);
        response.setData(null);
        return response;
    }
    
    public static ApiResponseVo error(String errorMessage) {
        ApiResponseVo response = new ApiResponseVo();
        response.setStatus(500);
        response.setCode("E");
        response.setMessage("[회원 탈퇴 오류] 관리자 문의 필요\n" + errorMessage);
        response.setResult(null);
        response.setTemplates(null);
        response.setData(null);
        return response;
    }
} 