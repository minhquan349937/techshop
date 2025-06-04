package com.example.techshop.domain.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WebhookRequest {
    private String webhookUrl;

    public WebhookRequest(String webhookUrl) {
        this.webhookUrl = webhookUrl;
    }
}
