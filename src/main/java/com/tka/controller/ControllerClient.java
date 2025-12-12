package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.tka.entity.Player;
import com.tka.entity.User;
import com.tka.service.ServiceClient;


@Controller
public class ControllerClient {
	
	@Autowired
	ServiceClient service;

	@GetMapping("/")
	public String navigateOnWelcomePage() {
		return "login";
	}
	
	@GetMapping("logincheck")
	public String homePage(@ModelAttribute User user, Model model) {
	boolean dataChecked= service.loginCheck(user);
	System.out.println(dataChecked);
	if(dataChecked) {
		List<Player> playerList = service.playerList();
		model.addAttribute("listOfPlayer", playerList);
		return "players";
		}else {
			model.addAttribute("errorMsg","Please enter correct credentials.");
		return "login";
		}
	
	}
}
