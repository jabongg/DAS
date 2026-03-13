package com.example.das.controller;

import com.example.das.service.FileLoggingService;
import com.example.das.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gps")
@RequiredArgsConstructor
public class GpsIngestController {

    private final FileLoggingService fileLoggingService;
    private final KafkaProducerService kafkaProducerService;

    @PostMapping("/ingest")
    public ResponseEntity<String> ingest(@RequestBody String payload) {

        if (payload == null || !payload.contains(",")) {
            return ResponseEntity.badRequest().body("INVALID PACKET");
        }

        String deviceId = payload.split(",")[0];

        // 1️⃣ Log to file (async) our backup only
        fileLoggingService.log(payload);

        // 2️⃣ Publish to Kafka
        kafkaProducerService.publish(deviceId, payload);

        return ResponseEntity.ok("ACCEPTED");
    }
}