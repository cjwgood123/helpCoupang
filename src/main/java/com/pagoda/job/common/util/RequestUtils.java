package com.pagoda.job.common.util;

import jakarta.servlet.http.HttpServletRequest;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * date           : 24. 7. 5.
 * description    : 공통 Request 관련 class
 */
public class RequestUtils {

    private RequestUtils() {
    }

    public static boolean isMultipartContent(HttpServletRequest request) {
        String contentType = request.getContentType();
        return (contentType != null && contentType.toLowerCase().startsWith("multipart/"));
    }

    public static Map<String, String> extractParameters(String requestBody) {
        Map<String, String> result = new HashMap<>();
        String[] pairs = requestBody.split("&");

        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2) {
                String key = URLDecoder.decode(keyValue[0], StandardCharsets.UTF_8);
                String value = URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8);
                result.put(key, value);
            }
        }

        return result;
    }
}