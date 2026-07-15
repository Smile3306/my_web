package com.smile.ops.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "smile")
public class AppProperties {
    private String companyName = "Smile Technologies";
    private String domain = "smile.com";
    private String apiBaseUrl = "https://api.smile.com/v1";
    private String aksk = "REDACTED_AKSK_EXAMPLE";
    private String webhookSecret = "REDACTED_WEBHOOK_SECRET";

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }

    public String getApiBaseUrl() { return apiBaseUrl; }
    public void setApiBaseUrl(String apiBaseUrl) { this.apiBaseUrl = apiBaseUrl; }

    public String getAksk() { return aksk; }
    public void setAksk(String aksk) { this.aksk = aksk; }

    public String getWebhookSecret() { return webhookSecret; }
    public void setWebhookSecret(String webhookSecret) { this.webhookSecret = webhookSecret; }
}
