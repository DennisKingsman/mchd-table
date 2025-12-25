package com.h2mock.h2console.contoller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Random;

@Slf4j
@RestController
public class MockOscriptController {

    private static long randomCounter = 0;

    @PostMapping(value = "/v2/jaja/finalState")
    public ResponseEntity postFinalState(
            @RequestHeader(name = "SOME-AUTH-HEADER") String header,
            @RequestBody String body) {
        log.info("postFinalState : {}, {}", header, body);

        if (randomCounter % 10 == 0) {
            log.warn("Token expired! Request #{} -> 401", randomCounter);
            return ResponseEntity.status(401).body("Token expired. Please re-authenticate.");
        }

        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/v2/jaja/admin/alarm")
    public ResponseEntity postAdminAlarm(@RequestBody String body) {
        log.info("postAdminAlarm : {}", body);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/getToken")
    public ResponseEntity<String> getToken(
            @RequestHeader(name = "Authorization", required = false) String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Basic ")) {
            return ResponseEntity.status(401).body("Unauthorized: Missing or invalid Authorization header");
        }

        String base64Credentials = authHeader.substring("Basic ".length()).trim();
        byte[] decoded = Base64.getDecoder().decode(base64Credentials);
        String credentials = new String(decoded, StandardCharsets.UTF_8);

        String[] parts = credentials.split(":", 2);
        if (parts.length != 2) {
            return ResponseEntity.status(401).body("Unauthorized: Invalid credentials format");
        }

        String username = parts[0];
        String password = parts[1];

        if (!"admin".equals(username) || !"password123".equals(password)) {
            return ResponseEntity.status(401).body("Unauthorized: Invalid credentials");
        }

        String token = "token_" + System.currentTimeMillis() + "_" + new Random().nextInt(1000);
        log.info("Generated token for user: {}", username);

        return ResponseEntity.ok(token);
    }

}

