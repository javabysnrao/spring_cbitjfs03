package com.cbit.springmvc_miniproject.controller;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import com.cbit.springmvc_miniproject.model.CricketPlayer;
import com.cbit.springmvc_miniproject.service.IPlayerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class PlayerController implements Controller{
	
	private IPlayerService iPlayerService;

	public void setiPlayerService(IPlayerService iPlayerService) {
		this.iPlayerService = iPlayerService;
	}

	@Override
	public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		String name = request.getParameter("name");
		String age = request.getParameter("age");
		Integer page = Integer.parseInt(age);
		String role = request.getParameter("role");
		String matches = request.getParameter("matches");
		Integer pmatches = Integer.parseInt(matches);
		String runs = request.getParameter("runs");
		Integer pruns = Integer.parseInt(runs);
		String address = request.getParameter("address");
		
		CricketPlayer cp = new CricketPlayer();
		cp.setName(name);
		cp.setAge(page);
		cp.setRole(role);
		cp.setMatches(pmatches);
		cp.setScore(pruns);
		cp.setAddress(address);
		
		int i = iPlayerService.addPlayer(cp);
		ModelAndView mav = new ModelAndView();
		if(i>0) {
			mav.setViewName("success");
		}else {
			mav.setViewName("failure");
		}
		return mav;
	}

}
