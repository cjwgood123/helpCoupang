package com.pagoda.job.login.controller;

import com.pagoda.job.common.config.OracleDataSourceConfig;
import com.pagoda.job.main.service.MainService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
@RequestMapping("/adm")
public class LoginController {
    private static final String LOGIN_URL = "/adm/auth/login";
    private static final String LOGIN_PAGE = "/login/login";

    @GetMapping("/auth/login")
    public String login(HttpServletRequest request, HttpServletResponse response, Model model) throws IOException {

        System.out.println(" auth check : "+SecurityContextHolder.getContext().getAuthentication().getPrincipal());

        if(SecurityContextHolder.getContext().getAuthentication().getPrincipal().equals("anonymousUser")){
            model.addAttribute("profile", System.getProperty("spring.profiles.active"));
            return LOGIN_PAGE;
        }

        return "redirect:" + (StringUtils.isEmpty(request.getParameter("returnUrl")) ? "/adm/auth/login" : request.getParameter("returnUrl"));
    }
}
