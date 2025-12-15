package com.cbit.springmvc_app2.controller;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import com.cbit.springmvc_app2.model.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UserFormController implements Controller{

	@Override
	public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String name = request.getParameter("uname");
		String email = request.getParameter("email");
		String contact = request.getParameter("contact");
		String address = request.getParameter("address");
		
		User user = new User(name,email,contact,address);
		
		ModelAndView mav = new ModelAndView();
		mav.addObject("u", user);
		mav.setViewName("userdisplay");
		return mav;
	}

}
