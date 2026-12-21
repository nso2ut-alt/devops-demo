package com.example.devops;

import java.util.LinkedHashMap;
import java.util.Map;

public class InfoService {
    public Map<String, String> info(String role, String version, String host) {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("app", "devops-demo");
        m.put("role", role);
        m.put("version", version);
        m.put("host", host);
        return m;
    }
}