package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @PostMapping
    public Map<String, Object> handleWebhook(@RequestBody Map<String, Object> payload) {
        System.out.println("Received Webhook Payload: " + payload);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Webhook received successfully");
        response.put("receivedData", payload);
        return response;
    }

    @GetMapping
    public Map<String, String> getWebhookInfo() {
        Map<String, String> res = new HashMap<>();
        res.put("status", "Webhook is ready");
        res.put("method", "GET working");
        return res;
    }
}
