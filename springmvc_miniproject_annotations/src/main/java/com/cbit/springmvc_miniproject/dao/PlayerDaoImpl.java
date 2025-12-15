package com.cbit.springmvc_miniproject.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.cbit.springmvc_miniproject.model.CricketPlayer;
import com.cbit.springmvc_miniproject.queryconstants.PlayerQueries;
import com.cbit.springmvc_miniproject.rowmapper.PlayerRowMapper;

@Repository
public class PlayerDaoImpl implements IPlayerDao{
	
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public int addPlayer(CricketPlayer cp) {
		return jdbcTemplate.update(PlayerQueries.SAVE_PLAYER, cp.getName(),cp.getAge(),cp.getRole(),cp.getMatches(),cp.getScore(),cp.getAddress());
	}

	@Override
	public List<CricketPlayer> getAllPlayers() {
		return jdbcTemplate.query(PlayerQueries.ALL_PLAYERS, new PlayerRowMapper());
	}

}
