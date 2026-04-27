package com.bloodbank.config;

import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;

@Configuration
public class ThreadConfig {

    @PostConstruct
    public void startBloodStockMonitor() {
        Thread monitorThread = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("[BloodStock Monitor] Checking blood stock levels...");
                    Thread.sleep(60000); // checks every 60 seconds
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        monitorThread.setDaemon(true);
        monitorThread.setName("BloodStockMonitorThread");
        monitorThread.start();
        System.out.println("[ThreadConfig] Blood Stock Monitor Thread started!");
    }
}