package com.example.demo.service;

import com.example.demo.model.EmailRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class EmailService {

    @Value("${openai.api.key}")
    private String apiKey;
    
    public String generateEmail(EmailRequest request) {

        return "Subject: " + request.getSubject() + "\n\n"
                + "Dear Sir/Madam,\n\n"
                + request.getContent() + "\n\n"
                + "Thank you.\nRegards.";
    }

//    public String generateEmail(EmailRequest request) {
//
//        String url = "https://api.openai.com/v1/chat/completions";
//
//        RestTemplate restTemplate = new RestTemplate();
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.setBearerAuth(apiKey);
//
//        // ✅ Improved Prompt (Step 2)
//        String prompt = "Write a " + request.getTone() + " professional email.\n"
//                + "Subject: " + request.getSubject() + "\n"
//                + "Details: " + request.getContent() + "\n\n"
//                + "Make it well-structured with:\n"
//                + "- Proper greeting\n"
//                + "- Clear body\n"
//                + "- Polite closing\n";
//
//        Map<String, Object> body = new HashMap<>();
//        body.put("model", "gpt-4o-mini");
//
//        List<Map<String, String>> messages = new ArrayList<>();
//
//        Map<String, String> msg = new HashMap<>();
//        msg.put("role", "user");
//        msg.put("content", prompt); // ✅ use improved prompt
//
//        messages.add(msg);
//        body.put("messages", messages);
//
//        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
//
//        ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
//
//        Map choice = (Map) ((List) response.getBody().get("choices")).get(0);
//        Map message = (Map) choice.get("message");
//
//        return message.get("content").toString();
//    }
}