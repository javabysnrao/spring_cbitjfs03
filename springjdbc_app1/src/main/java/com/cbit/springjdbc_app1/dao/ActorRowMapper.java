package com.cbit.springjdbc_app1.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.cbit.springjdbc_app1.model.Actor;

public class ActorRowMapper implements RowMapper<Actor>{

	@Override
	public Actor mapRow(ResultSet rs, int rowNum) throws SQLException {
		Actor a = new Actor();
		a.setId(rs.getInt("a_id"));
		a.setName(rs.getString("a_name"));
		a.setRole(rs.getString("a_role"));
		a.setRenumeration(rs.getDouble("a_renumeration"));
		a.setAddress(rs.getString("a_address"));
		return a;
	}

}
