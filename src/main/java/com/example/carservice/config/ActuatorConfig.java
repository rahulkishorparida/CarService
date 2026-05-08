package com.example.carservice.config;

import java.util.Map;

import org.springframework.core.env.Environment;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class ActuatorConfig {

    private final Environment env;

    @Bean
    public InfoContributor appInfo() {
        return builder -> {
            String[] profiles = env.getActiveProfiles();
         String activeprofile = profiles.length> 0 ? profiles[0]: "default";
         builder.withDetail("APP", Map.of(
                  "name", "CarApp",
                "activeProfile", activeprofile,
                "javaVersion", System.getProperty("java.version"),
                "os", System.getProperty("os.name")
         ));
        };
    }
}


// /actuator/metrics/http.server.requests
// http://localhost:9090/actuator/metrics/http.server.requests