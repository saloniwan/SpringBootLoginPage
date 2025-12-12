package com.tka.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Player;
import com.tka.entity.User;

@Repository
public class DaoClient {
	@Autowired
	SessionFactory sf;

	public boolean loginCheck(User user) {
		System.out.println("dao");
		Session openSession = sf.openSession();
		Criteria criteria = openSession.createCriteria(User.class);
		criteria.add(Restrictions.eq("username", user.getUsername()));
		criteria.add(Restrictions.eq("password", user.getPassword()));
		List<User> listOfUser = criteria.list();
		if (listOfUser != null && listOfUser.size() == 1) {
			return true;
		} else {
			return false;
		}
	}

	public List<Player> playerList() {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(Player.class);
		List<Player> list = criteria.list();
		for (Player player : list) {
			System.out.println(player);
		}
		return list;
	}
}
