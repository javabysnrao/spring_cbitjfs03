package com.cbit.springmvc_miniproject.controller;

import java.util.List;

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
public class AllPlayersController{
	
	@Autowired
	private IPlayerService iPlayerService;


	@RequestMapping(value = "/allplayers",method = RequestMethod.GET)
	public ModelAndView savePlayer(HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<CricketPlayer> cList = iPlayerService.getAllPlayers();
		ModelAndView mav = new ModelAndView();
		mav.addObject("cp", cList);
		mav.setViewName("allplayers");
		return mav;
	}

}
