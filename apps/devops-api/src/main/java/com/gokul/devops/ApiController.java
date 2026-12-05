
package com.gokul.devops;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "application", "DevOps Training API",
            "message", "Welcome to my DevOps project!"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "UP",
            "message", "Application is healthy"
        );
    }

    @GetMapping("/api/users")
    public List<Map<String, Object>> users() {
        return List.of(
            Map.of("id", 1, "name", "Gokul", "role", "DevOps Engineer"),
            Map.of("id", 2, "name", "Admin", "role", "Administrator")
        );
    }

    @GetMapping("/api/version")
    public Map<String, String> version() {
        return Map.of(
            "application", "devops-api",
            "version", "1.0.0"
        );
    }
}


