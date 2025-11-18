package com.pagoda.job.main.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequiredArgsConstructor
@RequestMapping("/{locale}/about")
public class AboutController {

    /**
     * CEO인사말
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/ceoMessage" })
	public ModelAndView ceoMessage(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/about/ceoMessage");

		return mv;
	}

    /**
     * 파고다소개
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/pagoda" })
	public ModelAndView pagodainfo(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/about/pagoda");
		mv.addObject("request",request);

		return mv;
	}


    /**
     * 채용 문의
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/contactUs" })
	public ModelAndView contactUs(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/about/contactUs");

		return mv;
	}

    /**
     * 분원 소개
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/branch" })
	public ModelAndView branch(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/about/branch");

		return mv;
	}

    /**
     * 파고다원 소개
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/pagodaone" })
	public ModelAndView pagodaone(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/about/pagodaone");

		return mv;
	}
}
