package com.sneha.fault_diagnosis.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GroqService {

@Value("${groq.api.key}")
    private String apiKey;

    public String diagnose(String errorLog, String machineType, String task) {

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        String prompt = switch (task) {
            case "diagnosis" -> "You are an industrial fault diagnosis expert. Analyze this error log/sensor data from a " + machineType + " and identify the root cause of the fault. Be specific and technical.\n\nData:\n" + errorLog;
            case "fix" -> "You are an industrial maintenance expert. Based on this error log/sensor data from a " + machineType + ", suggest step-by-step fixes and corrective actions.\n\nData:\n" + errorLog;
            case "prediction" -> "You are a predictive maintenance AI. Based on this error log/sensor data from a " + machineType + ", predict potential future failures and recommend preventive maintenance schedule.\n\nData:\n" + errorLog;
            case "severity" -> "Based on this error log/sensor data from a " + machineType + ", respond with ONLY ONE WORD: Critical, High, Medium, or Low - indicating severity level.\n\nData:\n" + errorLog;
            default -> "Analyze this data:\n" + errorLog;
        };

        Map<String, Object> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "llama-3.3-70b-versatile");
        body.put("max_tokens", 1000);
        body.put("messages", List.of(message));

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
            "https://api.groq.com/openai/v1/chat/completions",
            HttpMethod.POST,
            request,
            Map.class
        );

        Map responseBody = response.getBody();
        List<Map> choices = (List<Map>) responseBody.get("choices");
        Map messageResponse = (Map) choices.get(0).get("message");
        return (String) messageResponse.get("content");
    }
}