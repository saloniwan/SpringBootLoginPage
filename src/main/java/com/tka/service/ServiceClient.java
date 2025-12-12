package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.DaoClient;
import com.tka.entity.Player;
import com.tka.entity.User;

@Service
public class ServiceClient {
	@Autowired
	DaoClient dao;
	
	public boolean loginCheck(User user) {
		return dao.loginCheck(user);
	}

	public List<Player> playerList(){
		return dao.playerList();
	}
}
