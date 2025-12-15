package com.cbit.springmvc_miniproject.controller;

import java.util.List;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import com.cbit.springmvc_miniproject.model.CricketPlayer;
import com.cbit.springmvc_miniproject.service.IPlayerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AllPlayersController implements Controller{
	
	private IPlayerService iPlayerService;

	public void setiPlayerService(IPlayerService iPlayerService) {
		this.iPlayerService = iPlayerService;
	}

	@Override
	public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<CricketPlayer> cList = iPlayerService.getAllPlayers();
		ModelAndView mav = new ModelAndView();
		mav.addObject("cp", cList);
		mav.setViewName("allplayers");
		return mav;
	}

}
