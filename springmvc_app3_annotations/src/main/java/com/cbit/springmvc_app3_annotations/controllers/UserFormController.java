package com.cbit.springmvc_app3_annotations.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.cbit.springmvc_app3_annotations.model.User;

@Controller
public class UserFormController {
	
	@RequestMapping(value = "/registerdata",method = RequestMethod.POST)
	public ModelAndView readData(@ModelAttribute("user") User u) {
		ModelAndView mav = new ModelAndView();
		mav.addObject("u", u);
		mav.setViewName("userdisplay");
		return mav;
	}

}
