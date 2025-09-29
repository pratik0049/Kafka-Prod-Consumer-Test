package com.deliveryapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.deliveryapp.config.ApConstants;

@Service
public class KafkaService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final Logger logger = LoggerFactory.getLogger(KafkaService.class);

    // Constructor Injection
    public KafkaService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public boolean updateLocation(String location) {

        kafkaTemplate.send(ApConstants.LOCATION_TOPIC_NAME, location);
        logger.info("Message produced: {}", location);
        System.out.println("_________________________________");
    	
        return true;
    
    }
}
