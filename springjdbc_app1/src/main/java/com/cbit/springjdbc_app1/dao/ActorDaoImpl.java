package com.cbit.springjdbc_app1.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.cbit.springjdbc_app1.model.Actor;

public class ActorDaoImpl implements IActorDao{

	private JdbcTemplate jdbcTemplate;
	
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public int saveActor(Actor actor) {
		int result = jdbcTemplate.update("insert into actors(a_name,a_role,a_renumeration,a_address) values(?,?,?,?)",actor.getName(),actor.getRole(),actor.getRenumeration(),actor.getAddress());
		return result;
	}

	@Override
	public int deleteActorById(int id) {
		return jdbcTemplate.update("delete from actors where a_id=?", id);
	}

	@Override
	public int updateActor(Actor a) {
		return jdbcTemplate.update("update actors set a_name=?,a_role=?,a_renumeration=?,a_address=? where a_id=?",a.getName(),a.getRole(),a.getRenumeration(),a.getAddress(),a.getId());
	}

	@Override
	public List<Actor> getAllActors() {
		List<Actor> aList = jdbcTemplate.query("select * from actors", new ActorRowMapper());
		return aList;
	}

}
