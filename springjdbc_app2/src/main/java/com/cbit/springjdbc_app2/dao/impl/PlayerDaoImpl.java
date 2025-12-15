package com.cbit.springjdbc_app2.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.cbit.springjdbc_app2.dao.IPlayerDao;
import com.cbit.springjdbc_app2.model.Player;
import com.cbit.springjdbc_app2.rowmappers.PlayerRowMapper;

@Repository
public class PlayerDaoImpl implements IPlayerDao{

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public int savePlayer(Player p) {
		return jdbcTemplate.update("insert into players_info values(?,?,?,?,?)", p.getJersyNumber(),p.getPlayerName(),p.getGender(),p.getCategory(),p.getScoredRuns());
	}

	@Override
	public int deletePlayer(int jersyNo) {
		return jdbcTemplate.update("delete from players_info where p_jersyno=?", jersyNo);
	}

	@Override
	public int updatePlayer(Player p) {
		return jdbcTemplate.update("update players_info set p_name=?,p_category=? where p_jersyno=?", p.getPlayerName(),p.getCategory(),p.getJersyNumber());
	}

	@Override
	public List<Player> getAllPlayers() {
		return jdbcTemplate.query("select * from players_info", new PlayerRowMapper());
	}

	@Override
	public Player getPlayerById(int jersyNo) {
		return jdbcTemplate.queryForObject("select * from players_info where p_jersyno=?",new PlayerRowMapper(), jersyNo);
	}
}
