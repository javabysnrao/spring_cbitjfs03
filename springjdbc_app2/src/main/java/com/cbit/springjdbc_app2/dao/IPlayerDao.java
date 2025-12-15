package com.cbit.springjdbc_app2.dao;

import java.util.List;

import com.cbit.springjdbc_app2.model.Player;

public interface IPlayerDao {
	public int savePlayer(Player p);
	public int deletePlayer(int jersyNo);
	public int updatePlayer(Player p);
	public List<Player> getAllPlayers();
	public Player getPlayerById(int jersyNo);
}
