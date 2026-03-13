package com.example.das.service;

import com.example.das.config.StorageProperties;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class FileLoggingService {

    private final StorageProperties properties;
    private final BlockingQueue<String> queue = new LinkedBlockingQueue<>();
    private BufferedWriter writer;
    private volatile boolean running = true;

    public FileLoggingService(StorageProperties properties) {
        this.properties = properties;
    }

    @PostConstruct
    public void init() throws IOException {

        File file = new File(properties.getFilePath());
        file.getParentFile().mkdirs();

        writer = new BufferedWriter(new FileWriter(file, true));

        Thread worker = new Thread(this::processQueue);
        worker.setDaemon(true);
        worker.start();
    }

    public void log(String payload) {
        queue.offer(payload);
    }

    private void processQueue() {
        while (running) {
            try {
                String packet = queue.take();
                writer.write(packet);
                writer.newLine();
                writer.flush();
            } catch (Exception ignored) {}
        }
    }

    @PreDestroy
    public void shutdown() throws IOException {
        running = false;
        writer.close();
    }
}