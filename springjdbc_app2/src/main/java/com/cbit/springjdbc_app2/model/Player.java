package com.cbit.springjdbc_app2.model;

public class Player {

	private int jersyNumber;
	private String playerName;
	private String gender;
	private String category;
	private int scoredRuns;
	public int getJersyNumber() {
		return jersyNumber;
	}
	public String getPlayerName() {
		return playerName;
	}
	public String getGender() {
		return gender;
	}
	public String getCategory() {
		return category;
	}
	public int getScoredRuns() {
		return scoredRuns;
	}
	public void setJersyNumber(int jersyNumber) {
		this.jersyNumber = jersyNumber;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public void setScoredRuns(int scoredRuns) {
		this.scoredRuns = scoredRuns;
	}
	
}
