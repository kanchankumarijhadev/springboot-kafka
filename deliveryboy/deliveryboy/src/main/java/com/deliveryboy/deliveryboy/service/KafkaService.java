package com.deliveryboy.deliveryboy.service;

import com.deliveryboy.deliveryboy.config.AppConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class KafkaService {
    private Logger logger = Logger.getLogger(KafkaService.class.getName());
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public boolean updateLocation(String location){
        kafkaTemplate.send(AppConstants.LOCATION_UPDATE_TOPIC, location);
        this.logger.info("Location update sent to Kafka: " + location);
        return true;

    }

}
