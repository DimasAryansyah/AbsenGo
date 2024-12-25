package com.sibkm.clientapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import com.sibkm.clientapp.helper.SessionManager;

@Configuration
public class RestTemplateConfig {

    @Bean
    RestTemplate RestTemplate(SessionManager sessionManager) {
        RestTemplate restTemplate = new RestTemplate();

        restTemplate.getInterceptors().add((request, body, execution) -> {
            if (sessionManager.getSession() != null) {
                request.getHeaders().add("Cookie", "JSESSIONID=" + sessionManager.getSession());
            }
            return execution.execute(request, body);
        });

        return restTemplate;
    }
}
