package com.cbit.springmvc_miniproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cbit.springmvc_miniproject.dao.IPlayerDao;
import com.cbit.springmvc_miniproject.model.CricketPlayer;

@Service
public class PlayerServiceImpl implements IPlayerService{

	@Autowired
	private IPlayerDao iPlayerDao;
	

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
