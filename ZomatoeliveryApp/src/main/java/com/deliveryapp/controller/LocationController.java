package com.deliveryapp.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deliveryapp.service.KafkaService;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private KafkaService kafkaService;

    @PostMapping("/update")
    public ResponseEntity<?> updateLocation() {
    	
        String location = "(" + Math.round(Math.random() * 100) + " " + Math.round(Math.random() * 100) + ")";
        for(int i=0;i<=100000;i++) {
        kafkaService.updateLocation(location);
        }
        return ResponseEntity.ok(Map.of("message", "Location Updated", "location", location));
    }
}
