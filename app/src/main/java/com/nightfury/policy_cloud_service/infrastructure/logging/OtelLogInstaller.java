package com.nightfury.policy_cloud_service.infrastructure.logging;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.instrumentation.logback.appender.v1_0.OpenTelemetryAppender;
import org.springframework.stereotype.Component;

import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;

@Component
public class OtelLogInstaller {

    private final OpenTelemetry openTelemetry;

    public OtelLogInstaller(OpenTelemetry openTelemetry) {
        this.openTelemetry = openTelemetry;
    }

    @EventListener(ContextRefreshedEvent.class)
    public void onApplicationEvent() {
        // Force the Logback appender to use the Spring-managed OTel SDK
        OpenTelemetryAppender.install(openTelemetry);
        System.out.println(">>> OTel Logback Appender installed successfully.");
    }
}