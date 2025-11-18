package com.pagoda.job.main.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequiredArgsConstructor
@RequestMapping("/{locale}/program")
public class ProgramController {

    /**
     * 강의 소개 페이지
     * @param locale 언어 설정
     * @param lectureCate 강의 카테고리
     * @param request HTTP 요청 객체
     * @param model 모델 객체
     * @return 강의 소개 페이지
     * @throws Exception 예외 발생 시
     */
	@RequestMapping(value = { "/{lectureCate}" })
	public ModelAndView lectureEng(@PathVariable String locale, @PathVariable String lectureCate, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/program/"+lectureCate);

		return mv;
	}



}
