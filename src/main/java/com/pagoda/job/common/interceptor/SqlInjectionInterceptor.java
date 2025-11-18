//package com.pagoda.job.common.interceptor;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//
//
//import java.net.URLDecoder;
//import java.nio.charset.StandardCharsets;
//import java.util.Enumeration;
//import java.util.regex.Pattern;
//import java.util.regex.Pattern;
//import java.util.Enumeration;
//@Component
//@RequiredArgsConstructor
//public class SqlInjectionInterceptor implements HandlerInterceptor {
//
//	private static final Pattern SQL_KEYWORDS = Pattern.compile
//			("(?i)(SELECT|UPDATE|DELETE|INSERT|MERGE|DROP|TRUNCATE|ALTER|CREATE|TABLE|FROM|WHERE|AND|OR|UNION|JOIN)", Pattern.CASE_INSENSITIVE);
//
//	@Override
//	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//		// 전체 URL 검사
//		String fullUrl = request.getRequestURL().toString();
//		String queryString = request.getQueryString();
//		if (queryString != null) {
//			fullUrl += "?" + queryString;
//		}
//		String decodedUrl = URLDecoder.decode(fullUrl, StandardCharsets.UTF_8);
//		if (SQL_KEYWORDS.matcher(decodedUrl).find()) {
//			logAndRespond(request, response, "URL", decodedUrl);
//			return false;
//		}
//
//		// 파라미터 검사
//		Enumeration<String> params = request.getParameterNames();
//		while (params.hasMoreElements()) {
//			String param = params.nextElement();
//			String value = request.getParameter(param);
//			String decodedValue = URLDecoder.decode(value, StandardCharsets.UTF_8);
//			if (decodedValue != null && SQL_KEYWORDS.matcher(decodedValue).find()) {
//				logAndRespond(request, response, param, decodedValue);
//				return false;
//			}
//		}
//		return true;
//	}
//
//	private void logAndRespond(HttpServletRequest request, HttpServletResponse response, String paramName, String value) throws Exception {
//		System.out.println("Potential SQL injection detected: IP=" + request.getRemoteAddr() + ", " + paramName + "=" + value);
//		response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Potential SQL injection detected");
//	}
//}
//
