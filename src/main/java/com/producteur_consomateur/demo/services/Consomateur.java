package com.producteur_consomateur.demo.services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consomateur {
    @KafkaListener(topics = "first_topic", groupId = "firstGroup")
    public void listenToTopic(String message) {
        System.out.println("====================== the message received ==========================");
        System.out.println("============ " + message + " ============");
        System.out.println("======================================================================");
    }
}