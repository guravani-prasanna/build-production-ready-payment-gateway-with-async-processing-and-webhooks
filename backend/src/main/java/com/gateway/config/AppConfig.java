package com.gateway.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "app")
public class AppConfig {

    private boolean testMode;
    private long testProcessingDelay;
    private boolean testPaymentSuccess;
    private boolean webhookRetryIntervalsTest;
}
