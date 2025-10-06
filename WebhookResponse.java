package com.example.bajaj;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WebhookResponse {
	 @JsonProperty("webhook URL to submit your answer")
	    private String webhookUrl;

	    private String accessToken;
	    public String getWebhookUrl() { return webhookUrl; }
	    public void setWebhookUrl(String webhookUrl) { this.webhookUrl = webhookUrl; }
	    public String getAccessToken() { return accessToken; }
	    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
	}

