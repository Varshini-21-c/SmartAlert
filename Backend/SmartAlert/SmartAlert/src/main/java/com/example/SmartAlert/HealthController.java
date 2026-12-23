package com.example.SmartAlert;

import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
class HealthController {
    @CrossOrigin(origins = "${FRONTEND_ORIGIN:http://localhost:5173}")
    @GetMapping("/api/health")
    Map<String, String> health() {
        return Map.of("status", "UP", "revision",
                System.getenv().getOrDefault("RENDER_GIT_COMMIT", "local"));
    }
}
