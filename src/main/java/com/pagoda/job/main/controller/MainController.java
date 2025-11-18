package com.pagoda.job.main.controller;

import com.pagoda.job.common.Constants;
import com.pagoda.job.common.util.LocaleUtil;
import com.pagoda.job.main.service.MainService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.io.IOException;
import java.util.Locale;

@Controller
@RequiredArgsConstructor
@RequestMapping("/{locale}/main")
public class MainController {

    private final MainService mainService;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    @Autowired
    MessageSource messageSource;

    // mybatis 설정이 제대로 되어있는지 check
    @PostConstruct
    public void checkMyBatisSettings() {
        Configuration configuration = sqlSessionFactory.getConfiguration();
    }

    /**
     * 메인 홈페이지
     * @param locale 언어 설정
     * @param request HTTP 요청 객체
     * @param response HTTP 응답 객체
     * @return 메인 홈페이지
     * @throws IOException 입출력 예외 발생 시
     */
    @GetMapping("/home")
    public ModelAndView home(@PathVariable String locale, HttpServletRequest request, HttpServletResponse response) throws IOException {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/main/home");
        mv.addObject("home", "start~~~~~~~~~~~~~~~~~~~~~~");
        return mv;
    }

	@RequestMapping(value = { "/changeLocal" })
	public String changeLocal(@RequestParam String lang, HttpServletRequest request) throws Exception {
        String currentLang = LocaleContextHolder.getLocale().getLanguage(); // 'en', 'ko' 등을 가져옴
        String refererURI = request.getHeader("referer");
        String redirectURL = "redirect:"+refererURI.replaceFirst("^https?://[^/]+", "").replace("/"+currentLang+"/", "/"+lang+"/");
		return redirectURL;
	}
}
