//package com.pagoda.job.common.interceptor;
//
//import com.pagoda.job.common.mapper.LoggingMapper;
//import com.pagoda.job.common.support.CustomContentCachingRequestWrapper;
//import com.pagoda.job.common.util.CommonUtils;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import lombok.RequiredArgsConstructor;
//import org.apache.commons.lang3.StringUtils;
//import org.mybatis.spring.annotation.MapperScan;
//import org.springframework.security.core.context.SecurityContext;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//import org.springframework.web.servlet.ModelAndView;
//
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.time.LocalDate;
//import java.util.Enumeration;
//
//@Component
//@RequiredArgsConstructor
//@MapperScan("com.pagoda.job.common.mapper")
//public class LoggingInterceptor implements HandlerInterceptor {
//    //private final LoggingMapper loggingMapper;
//
//
//    @Override
//    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
//        CustomContentCachingRequestWrapper cachingReq = null;
//        String reqBody = "";
///*
//        if (!PabisUtils.isMultipartContent(req)) {
//            cachingReq = (CustomContentCachingRequestWrapper) req;
//            reqBody = getReqBody(cachingReq);
//        }
//
//        // 로그 저장 (file)
//        //ProcotolLog.setLog(req, reqBody);
//
//        HttpSession session = req.getSession(false);
//        SecurityContext securityContext = null;
//
//
//        AdminUserVo userVo = null;
//
//        if (session != null) {
//            securityContext = (SecurityContext) session.getAttribute("SPRING_SECURITY_CONTEXT");
//            if (securityContext != null && securityContext.getAuthentication() != null && securityContext.getAuthentication().isAuthenticated()) {
//                Object principal = securityContext.getAuthentication().getPrincipal();
//                if (principal instanceof AdminUserVo) {
//                    userVo = (AdminUserVo) principal;
//                }
//            }
//        }
//
//*/
//
//        // 파라미터 세팅
//        StringBuilder sb = new StringBuilder();
//        Enumeration<String> params = req.getParameterNames();
//        while (params.hasMoreElements()) {
//            String name = params.nextElement();
//            String value = req.getParameter(name);
//            sb.append(name + " : " + value + " ");
//        }
//
//        String values = sb.toString();
//        if (values.getBytes().length > 4000) {
//            values = values.substring(0, 3999);
//        }
//        if (reqBody.getBytes().length > 4000 || reqBody.length() > 4000) {
//            reqBody = reqBody.substring(0, 3999);
//        }
//
///*
//        if (PabisUtils.isMultipartContent(req)) {
//            reqBody = "EXCEL_UPLOAD";
//        }
//
//        AccessLogDto accessLogDto = new AccessLogDto();
//        accessLogDto.setYear(LocalDate.now().getYear());
//        accessLogDto.setAccId(adminMapper.selectSeqAccess());
//        accessLogDto.setSystemCd("PABIS");
//        accessLogDto.setDomain(
//            (StringUtils.isNotBlank(req.getHeader("x-forwarded-proto")) ? req.getHeader("x-forwarded-proto") : req.getScheme()) + "://" + req.getServerName());
//        accessLogDto.setUrl(req.getRequestURI());
//        accessLogDto.setUserIp(ProcotolLog.getIp(req));
//        accessLogDto.setUserAgent(req.getHeader("user-agent"));
//        accessLogDto.setParams(StringUtils.isNotEmpty(reqBody) ? reqBody : values.trim());
//        accessLogDto.setComKey(null);
//        accessLogDto.setUserId(userVo != null ? userVo.getAdminId() : null);
//        accessLogDto.setMId(null);
//        accessLogDto.setErrMsg("");
//        accessLogDto.setWorkingTm(0);
//        accessLogDto.setReqTime(System.currentTimeMillis());
//
//        // 세션 저장 및 엑세스 로그 등록
//        req.setAttribute("ACCESS_INFO", accessLogDto);
//        adminMapper.insertAccessLog(accessLogDto);
//        */
//
//        return HandlerInterceptor.super.preHandle(req, res, handler);
//    }
//
//    @Override
//    public void postHandle(HttpServletRequest req, HttpServletResponse res, Object handler, ModelAndView modelAndView) throws Exception {
//        HandlerInterceptor.super.postHandle(req, res, handler, modelAndView);
//    }
//
//    @Override
//    public void afterCompletion(HttpServletRequest req, HttpServletResponse res, Object handler, Exception ex) throws Exception {
//        /*
//        AccessLogDto accessLogDto = (AccessLogDto) req.getAttribute("ACCESS_INFO");
//        accessLogDto.setYear(LocalDate.now().getYear());
//        accessLogDto.setWorkingTm((System.currentTimeMillis() - (long) accessLogDto.getReqTime() / 1000.000));
//
//        if (ex != null) {
//            StackTraceElement stack[] = ex.getStackTrace();
//            StringBuilder sb = new StringBuilder();
//            sb.append("[" + res.getStatus() + "] ");
//            sb.append(ex.toString());
//            sb.append(stack.length > 0 ? "|" + stack[0].toString() : "");
//            accessLogDto.setErrMsg(sb.toString());
//        }
//
//        // 엑세스 로그 수정
//        adminMapper.updateAccessLog(accessLogDto);
//        */
//        HandlerInterceptor.super.afterCompletion(req, res, handler, ex);
//    }
//
//    private String getReqBody(CustomContentCachingRequestWrapper req) {
//        StringBuilder sb = new StringBuilder();
//        try (BufferedReader bufferedReader = new BufferedReader(
//            new InputStreamReader(req.getInputStream(), req.getCharacterEncoding()))) {
//            String line;
//            while ((line = bufferedReader.readLine()) != null) {
//                sb.append(line);
//            }
//        } catch (IOException e) {
//            sb.append(e.getMessage());
//        }
//        return sb.toString();
//    }
//
//}
