package com.example.devops;

import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/visits")
public class VisitController {

    private final JdbcTemplate jdbc;

    public VisitController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @PostMapping
    public Map<String, Object> add() {
        jdbc.update("INSERT INTO visit (visited_at) VALUES (NOW())");
        return count();
    }

    @GetMapping
    public Map<String, Object> count() {
        Long n = jdbc.queryForObject("SELECT COUNT(*) FROM visit", Long.class);
        return Map.of("visits", n);
    }
}