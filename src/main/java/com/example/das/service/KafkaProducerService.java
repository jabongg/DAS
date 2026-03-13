package com.example.das.service;


import com.example.das.config.KafkaTopicProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTopicProperties topicProperties;

    public void publish(String deviceId, String payload) {
        kafkaTemplate.send(
                topicProperties.getGpsRaw(),
                deviceId,   // partition key
                payload
        );
    }
}