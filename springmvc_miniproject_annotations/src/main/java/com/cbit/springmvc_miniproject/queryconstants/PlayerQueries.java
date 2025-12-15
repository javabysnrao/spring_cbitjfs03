package com.cbit.springmvc_miniproject.queryconstants;

public interface PlayerQueries {

	String SAVE_PLAYER ="insert into players(p_name,p_age,p_role,p_matches,p_scores,p_address) values(?,?,?,?,?,?)";
	String ALL_PLAYERS = "select * from players";
}
