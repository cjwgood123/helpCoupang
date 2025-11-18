package com.pagoda.job.main.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequiredArgsConstructor
@RequestMapping("/{locale}/sitemap")
public class SitemapController {

    /**
     * 개인정보처리방침
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/privacyPopup" })
	public ModelAndView privacyPopup(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/sitemap/privacyPopup");

		return mv;
	}

    /**
     * 이전개인정보처리방침
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/privacyPopup/{idx}" })
	public ModelAndView privacyPopup(@PathVariable String locale, @PathVariable String idx, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/sitemap/privacyPopup"+idx);

		return mv;
	}

    /**
     * 이용약관
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/termsofusePopup" })
	public ModelAndView termsofusePopup(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/sitemap/termsofusePopup");

		return mv;
	}

    /**
     * 사이트맵
     * @param request
     * @param model
     * @return
     * @throws Exception
     */
	@RequestMapping(value = { "/sitemap" })
	public ModelAndView sitemap(@PathVariable String locale, HttpServletRequest request, Model model) throws Exception {
		ModelAndView mv = new ModelAndView();
        mv.setViewName("views/"+locale+"/sitemap/sitemap");

		return mv;
	}

}
