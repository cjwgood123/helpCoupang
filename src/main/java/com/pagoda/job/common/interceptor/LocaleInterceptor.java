package com.pagoda.job.common.interceptor;

import com.pagoda.job.common.util.LocaleUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.util.Enumeration;
import java.util.Locale;

@Component
@RequiredArgsConstructor
public class LocaleInterceptor implements HandlerInterceptor {

    private LocaleResolver localeResolver;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		HttpSession hses = request.getSession();
		Class<?> clazz = handler.getClass();
		Logger logger = LoggerFactory.getLogger(clazz);

		String reqUrl = "";
		String reqSubUrl = "";
		String refererUrl;
		String reqHeaderDump;
		String reqParamDump;
		StringBuffer sb;
		String qs;
		String scheme	= "";

		reqSubUrl	= request.getRequestURI();
		scheme		= request.getScheme();

		if (logger.isInfoEnabled()) {

			Enumeration<?> en;
			boolean flag;

			sb = new StringBuffer();
			sb.append(request.getRequestURL());
			qs = request.getQueryString();
			if (qs != null) {
				sb.append("?").append(qs);
			}
			reqUrl = sb.toString();
			refererUrl = request.getHeader("referer") == null ? "" : request.getHeader("referer");
			sb.setLength(0);
			en = request.getHeaderNames();
			flag = false;
			while (en.hasMoreElements()) {
				String hnm;

				hnm = (String) en.nextElement();
				if (flag) {
					sb.append("\n");
				} else {
					flag = true;
				}
				sb.append("|    - ").append(hnm).append(" : ").append(request.getHeader(hnm));
			}
			reqHeaderDump = sb.toString();
			sb.setLength(0);
			en = request.getParameterNames();
			flag = false;
			while (en.hasMoreElements()) {
				String pnm;
				String[] pvs;

				if (flag) {
					sb.append("\n");
				} else {
					flag = true;
				}
				pnm = (String) en.nextElement();
				sb.append("|    - ").append(pnm).append(" : ");

				pvs = request.getParameterValues(pnm);
				for (int i = 0; i < pvs.length; i++) {
					if (i > 0) {
						sb.append(", ");
					}
					sb.append("\"").append(pvs[i]).append("\"");
				}
			}
			reqParamDump = sb.toString();
			logger.debug(" \n"
					+ "+------------------------------------------------------------------------------------------------------------------------------+ \n"
					+ "|  SESSION ID  : {} \n"
					+ "|  REQUEST URL : {} \n"
					+ "|  REQUEST SUB URL : {} \n"
					+ "|  REFFER URL : {} \n"
					+ "|  REQUEST HEADER  : \n{} \n"
					+ "|  REQUEST PARAMETER : \n{} \n"
					+ "+------------------------------------------------------------------------------------------------------------------------------+ \n",
					hses.getId(), reqUrl, reqSubUrl, refererUrl, reqHeaderDump, reqParamDump);
		}

		String locale	= "ko";
		if ( reqSubUrl.indexOf(request.getContextPath() + "/en")>-1 || reqSubUrl.indexOf(request.getContextPath() + "/EN")>-1 ){
			locale	= "en";
		}

		// @PathVariable /en/ 존재시 영문으로 언어 강제 변경
		if (reqSubUrl.indexOf(request.getContextPath() + "/en") == 0 || reqSubUrl.indexOf(request.getContextPath() + "/EN") == 0) {
			hses.setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, Locale.ENGLISH);
		} else {
			hses.setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, Locale.KOREA);
		}

		String requestURI = request.getRequestURI();

        // 기본 경로 (/)에 접근할 때, 로케일에 맞는 경로로 리다이렉트
        if (requestURI.equals("/")) {
			/*
			try {
				//String currentLocale = LocaleUtil.getLocale(request);
				System.out.println("LocaleContextHolder.getLocale() ::: "+ LocaleContextHolder.getLocale());
				System.out.println("LocaleContextHolder.getLocale().getLanguage() : " + LocaleContextHolder.getLocale().getLanguage());
			}catch(Exception e){
				System.out.println("errrrrrrrrrrrrrrrrr : " + e.getMessage());
			}
			*/

			String currentLocale = LocaleContextHolder.getLocale().getLanguage();
            //String locale = currentLocale.getLanguage();  // 'en', 'ko' 등을 가져옴

            // 로케일에 맞는 리다이렉트 경로로 이동
            response.sendRedirect("/" + currentLocale + "/main/home");
            return false;  // 리다이렉트 후 더 이상 처리되지 않도록 false 반환
        }

        return true;  // 다른 경로는 정상적으로 처리
    }



    @Override
    public void postHandle(HttpServletRequest req, HttpServletResponse res, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(req, res, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest req, HttpServletResponse res, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(req, res, handler, ex);
    }
}

