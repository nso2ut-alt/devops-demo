package com.example.devops;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final InfoService info = new InfoService();

    @Value("${APP_ROLE:api}")
    private String role;

    @Value("${APP_VERSION:v1}")
    private String version;

    @GetMapping("/")
    public Map<String, String> hello() throws UnknownHostException {
        return info.info(role, version, InetAddress.getLocalHost().getHostName());
    }
}