package com.cbit.springmvc_miniproject.service;

import java.util.List;

import com.cbit.springmvc_miniproject.model.CricketPlayer;

public interface IPlayerService {
	public int addPlayer(CricketPlayer cp);
	public List<CricketPlayer> getAllPlayers();
}
