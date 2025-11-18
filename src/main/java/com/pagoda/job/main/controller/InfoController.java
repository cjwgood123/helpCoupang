package com.pagoda.job.main.controller;

import com.pagoda.job.common.util.CommonUtils;
import com.pagoda.job.common.util.LocaleUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.Locale;

@Controller
@RequiredArgsConstructor
@RequestMapping("/{locale}/info")
public class InfoController {

    /**
     * 비자 정보 페이지
     * @param locale 언어 설정
     * @param vid 비자 ID
     * @param cate_cd 카테고리 코드
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return 비자 정보 페이지
     * @throws Exception 예외 발생 시
     */
	@RequestMapping(value = { "/visaView/{vid}/{cate_cd}" })
	public ModelAndView visaView(@PathVariable String locale, @PathVariable String vid, @PathVariable String cate_cd, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
		if(locale.equals(Locale.ENGLISH)) {
			if (vid.equals("2")) {
				mv.setViewName("views/" + locale + "/info/visaView" + vid + "-" + cate_cd);
			} else {
				mv.setViewName("views/" + locale + "/info/visaView" + vid);
			}
		}else{
			mv.setViewName("views/" + locale + "/info/visaView" + vid);
		}


        mv.addObject("vid",vid);
		mv.addObject("cate_cd",cate_cd);

		return mv;
	}

	/**
     * 서브페이지
     * @param locale 언어 설정
     * @param vid 페이지 ID
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return 서브페이지
     * @throws Exception 예외 발생 시
     */
	@RequestMapping(value = { "/infoView/{vid}" })
	public ModelAndView infoView(@PathVariable String locale, @PathVariable String vid, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/info/infoView"+vid);

		return mv;
	}

    /**
     * FAQ 페이지
     * @param locale 언어 설정
     * @param cate_cd 카테고리 코드
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return FAQ 페이지
     * @throws Exception 예외 발생 시
     */
	@RequestMapping(value = { "/faq/{cate_cd}" })
	public ModelAndView faq(@PathVariable String locale, @PathVariable String cate_cd, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/info/faq");
		mv.addObject("cate_cd", cate_cd);

		return mv;
	}

    /**
     * Medical Check 페이지
     * @param locale 언어 설정
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return Medical Check 페이지
     * @throws Exception 예외 발생 시
     */
	@RequestMapping(value = { "/medicalCheck" })
	public ModelAndView faq(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/info/medicalCheck");

		return mv;
	}

    /**
     * Housing 페이지
     * @param locale 언어 설정
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return Housing 페이지
     * @throws Exception 예외 발생 시
     */
	@RequestMapping(value = { "/housing" })
	public ModelAndView housing(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/info/housing");

		return mv;
	}

    @RequestMapping(value = {"/faq"})
    public String faqPage() {
        return "views/ko/info/faq";
    }

}
