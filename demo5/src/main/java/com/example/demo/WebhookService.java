package com.example.demo;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void executeWebhookFlow() {
        String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        // Prepare user info
        Map<String, String> body = new HashMap<>();
        body.put("name", "Pallavi C O");
        body.put("regNo", "U25UV22T064040");
        body.put("email", "pallavi.co@campusuvce.in");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        try {
            // Step 1: Call generateWebhook API
            ResponseEntity<Map> response = restTemplate.postForEntity(generateUrl, request, Map.class);
            Map<String, Object> responseBody = response.getBody();

            if (responseBody != null) {
                String webhookUrl = (String) responseBody.get("webhook");
                String accessToken = (String) responseBody.get("accessToken");

                System.out.println("Webhook URL: " + webhookUrl);
                System.out.println("Access Token: " + accessToken);

                // Step 2: Send user info to the webhook
                sendUserInfoToWebhook(webhookUrl, accessToken, body);
            } else {
                System.err.println("No response from generateWebhook API.");
            }

        } catch (HttpServerErrorException e) {
            System.err.println("Server error: " + e.getResponseBodyAsString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendUserInfoToWebhook(String webhookUrl, String accessToken, Map<String, String> userInfo) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(accessToken); // Use Bearer token for authorization

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(userInfo, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(webhookUrl, entity, String.class);
            System.out.println("Webhook submission response: " + response.getBody());
        } catch (HttpClientErrorException e) {
            System.err.println("Client error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
        } catch (HttpServerErrorException e) {
            System.err.println("Server error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
