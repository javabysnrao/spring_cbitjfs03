package com.cbit.springjdbc_app1.dao;

import java.util.List;

import com.cbit.springjdbc_app1.model.Actor;

public interface IActorDao {
	public int saveActor(Actor actor);
	public int deleteActorById(int id);
	public int updateActor(Actor a);
	public List<Actor> getAllActors();
}
