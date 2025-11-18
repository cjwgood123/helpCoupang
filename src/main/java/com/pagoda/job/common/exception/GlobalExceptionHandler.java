package com.pagoda.job.common.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MultipartException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.HashMap;
import java.util.Map;

/**
 * date           : 2024. 10. 15.
 * description    : Exception 발생시 해당 Exception들을 처리하기 위한 로직들이 정의된 Class
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger errorLog = LoggerFactory.getLogger("errorLog");

    /**
     * description  : 404 오류화면 연결
     */
    @ExceptionHandler({NoResourceFoundException.class})
    public ModelAndView handle404Exception(NoResourceFoundException e){
        errorLog.error(e.getMessage(),e);
        return new ModelAndView("error/404");
    }

    /**
     * description  : 500 오류화면 연결
     */
    @ExceptionHandler({RuntimeException.class})
    public ModelAndView handleRuntimeException(RuntimeException e){
        errorLog.error(e.getMessage(),e);
        return new ModelAndView("error/500");
    }

    // 1. 확장자 필터링 실패 (우리가 던진 IllegalArgumentException)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        return buildError("유효하지 않은 파일입니다: " + ex.getMessage());
    }

    // 2. Multipart 파싱 실패 (파일 크기 초과 등 포함)
    @ExceptionHandler(MultipartException.class)
    public ResponseEntity<Map<String, Object>> handleMultipart(MultipartException ex) {
        return buildError("파일 업로드 중 오류가 발생했습니다. 허용된 형식 또는 크기를 확인해주세요.");
    }

    private ResponseEntity<Map<String, Object>> buildError(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        return ResponseEntity.
                badRequest().body(response);
    }
}

