package com.example.das.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "kafka.topic")
public class KafkaTopicProperties {
    private String gpsRaw;
}