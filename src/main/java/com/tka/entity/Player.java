package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Player {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
	int pid;
	String playerName;
	String playerAge;
	public Player() {
		// TODO Auto-generated constructor stub
	}
	public Player(int pid, String playerName, String playerAge) {
		super();
		this.pid = pid;
		this.playerName = playerName;
		this.playerAge = playerAge;
	}
	public Player(String playerName, String playerAge) {
		super();
		this.playerName = playerName;
		this.playerAge = playerAge;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPlayerName() {
		return playerName;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public String getPlayerAge() {
		return playerAge;
	}
	public void setPlayerAge(String playerAge) {
		this.playerAge = playerAge;
	}
	@Override
	public String toString() {
		return "Player [pid=" + pid + ", playerName=" + playerName + ", playerAge=" + playerAge + "]";
	}
	
}
