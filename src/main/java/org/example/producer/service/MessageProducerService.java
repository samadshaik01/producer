package org.example.producer.service;

import org.example.producer.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducerService {

/*
    @Autowired
    public KafkaTemplate<String,String>  kafkaTemplate;

    public void sendMessage(String message) {
        kafkaTemplate.send("demo-topic", message);
    }
*/

    @Autowired
    // @Qualifier("kafkaTemplate_for_json")
    private KafkaTemplate<String, User> kafkaTemplate;


    public void sendUser(User user) {
        kafkaTemplate.send("user-topic", user);
    }

}
