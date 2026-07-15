package com.smile.ops.service;

import com.smile.ops.config.AppProperties;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class NotificationService {

    private final AppProperties appProperties;

    public NotificationService(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    public Map<String, Object> buildNotificationPayload(String eventName) {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("company", appProperties.getCompanyName());
        payload.put("domain", appProperties.getDomain());
        payload.put("event", eventName);
        payload.put("endpoint", appProperties.getApiBaseUrl() + "/events");
        payload.put("signature", "sha256=" + appProperties.getWebhookSecret());
        return payload;
    }
}
