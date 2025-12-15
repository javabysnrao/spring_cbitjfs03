package com.cbit.springmvc_miniproject.dao;

import java.util.List;

import com.cbit.springmvc_miniproject.model.CricketPlayer;

public interface IPlayerDao {
    public int addPlayer(CricketPlayer cp);
    public List<CricketPlayer> getAllPlayers();
}
