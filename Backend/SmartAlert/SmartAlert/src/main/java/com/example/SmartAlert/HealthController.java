package com.example.SmartAlert;

import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;

@RestController
class HealthController {
    private final JdbcTemplate jdbc;

    HealthController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @CrossOrigin(origins = "${FRONTEND_ORIGIN:http://localhost:5173}")
    @GetMapping("/api/health")
    Map<String, String> health() {
        try {
            Integer count = jdbc.queryForObject(
                    "SELECT COUNT(*) FROM information_schema.schemata WHERE LOWER(schema_name) = 'smartalert'",
                    Integer.class);
            if (!Integer.valueOf(1).equals(count)) {
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE);
            }
        } catch (DataAccessException unavailable) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE);
        }
        return Map.of("status", "UP", "database", "UP", "revision",
                System.getenv().getOrDefault("RENDER_GIT_COMMIT", "local"));
    }
}
