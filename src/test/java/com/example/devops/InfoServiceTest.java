package com.example.devops;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class InfoServiceTest {

    @Test
    void infoContainsRoleAndVersion() {
        Map<String, String> m = new InfoService().info("api", "v1", "pod-1");
        assertEquals("devops-demo", m.get("app"));
        assertEquals("admin", m.get("role"));
        assertEquals("v1", m.get("version"));
        assertEquals("pod-1", m.get("host"));
    }
}