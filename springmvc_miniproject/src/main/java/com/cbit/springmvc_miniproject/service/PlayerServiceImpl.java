package com.cbit.springmvc_miniproject.service;

import java.util.List;

import com.cbit.springmvc_miniproject.dao.IPlayerDao;
import com.cbit.springmvc_miniproject.model.CricketPlayer;

public class PlayerServiceImpl implements IPlayerService{

	private IPlayerDao iPlayerDao;
	
	public void setiPlayerDao(IPlayerDao iPlayerDao) {
		this.iPlayerDao = iPlayerDao;
	}

	@Override
	public int addPlayer(CricketPlayer cp) {
		int i = iPlayerDao.addPlayer(cp);//Calling a dao method
		return i;
	}

	@Override
	public List<CricketPlayer> getAllPlayers() {
		return iPlayerDao.getAllPlayers();
	}

}
