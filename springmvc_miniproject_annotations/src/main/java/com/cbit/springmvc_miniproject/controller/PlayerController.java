package com.cbit.springmvc_miniproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.cbit.springmvc_miniproject.model.CricketPlayer;
import com.cbit.springmvc_miniproject.service.IPlayerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class PlayerController{

	@Autowired
	private IPlayerService iPlayerService;

	@RequestMapping(value = "/addplayer",method = RequestMethod.POST)
	public ModelAndView savePlayer(HttpServletRequest request, HttpServletResponse response) throws Exception {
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
