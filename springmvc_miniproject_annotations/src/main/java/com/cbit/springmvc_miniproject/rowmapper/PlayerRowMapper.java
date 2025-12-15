package com.cbit.springmvc_miniproject.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.cbit.springmvc_miniproject.model.CricketPlayer;

public class PlayerRowMapper implements RowMapper<CricketPlayer>{

	@Override
	public CricketPlayer mapRow(ResultSet rs, int rowNum) throws SQLException {
		CricketPlayer cp = new CricketPlayer();
		cp.setId(rs.getInt("p_id"));
		cp.setName(rs.getString("p_name"));
		cp.setAge(rs.getInt("p_age"));
		cp.setRole(rs.getString("p_role"));
		cp.setMatches(rs.getInt("p_matches"));
		cp.setScore(rs.getInt("p_scores"));
		cp.setAddress(rs.getString("p_address"));
		return cp;
	}

}
