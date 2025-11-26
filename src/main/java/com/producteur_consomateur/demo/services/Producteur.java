package com.producteur_consomateur.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producteur {
	@Autowired
	KafkaTemplate<String, String> kafkaTemplate;

	public void sendMessageToTopic(String message) {
        kafkaTemplate.send("first_topic", message);
		System.out.println("===============The Message Sent=================");
		System.out.println("====== " + message + " ======");
		System.out.println("================================================\n");
	}
}