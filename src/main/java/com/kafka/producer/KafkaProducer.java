package com.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, Employee> kafkaTemplate;
    private static final String TOPIC = "employee-topic3";

    public KafkaProducer(KafkaTemplate<String, Employee> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String sendEmployee(Employee employee){
        kafkaTemplate.send(TOPIC,employee);
        return "sent employee to kafka : "+employee;
    }

}
