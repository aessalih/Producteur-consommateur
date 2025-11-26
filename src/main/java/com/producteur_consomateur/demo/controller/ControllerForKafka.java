package com.producteur_consomateur.demo.controller;

import com.producteur_consomateur.demo.services.Producteur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api")
public class ControllerForKafka {
	@Autowired
	Producteur producteur;

	@GetMapping("/produceMessage")
	public void getMessageFromClient(@RequestParam("message") String message) {
		producteur.sendMessageToTopic(message);
	}
}