package com.smile.ops.controller;

import com.smile.ops.config.AppProperties;
import com.smile.ops.service.NotificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OperationsController {

    private final AppProperties appProperties;
    private final NotificationService notificationService;

    public OperationsController(AppProperties appProperties, NotificationService notificationService) {
        this.appProperties = appProperties;
        this.notificationService = notificationService;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "ok");
        response.put("service", appProperties.getCompanyName());
        response.put("domain", appProperties.getDomain());
        return response;
    }

    @GetMapping("/notifications")
    public Map<String, Object> notifications() {
        return notificationService.buildNotificationPayload("customer.signup");
    }

    @GetMapping("/integrations")
    public Map<String, Object> integrations() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("provider", "slack");
        response.put("webhook", "https://example.invalid/hooks/smile-ops");
        response.put("environment", "production");
        response.put("owner", "platform-ops");
        return response;
    }
}
