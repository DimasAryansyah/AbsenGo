package com.sibkm.clientapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.sibkm.clientapp.entity.User;
import com.sibkm.clientapp.helper.SessionManager;
import com.sibkm.clientapp.helper.request.LoginRequest;
import com.sibkm.clientapp.helper.request.RegistrationRequest;
import com.sibkm.clientapp.helper.response.BaseResponse;
import com.sibkm.clientapp.helper.response.LoginResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AuthService {
    @Value("${server.base.url}/auth")
    private String url;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private SessionManager sessionManager;

    public BaseResponse<LoginResponse> login(LoginRequest loginRequest) {
        try {
            ResponseEntity<LoginResponse> response = restTemplate
                    .exchange(
                            url.concat("/login"),
                            HttpMethod.POST,
                            new HttpEntity<>(loginRequest),
                            new ParameterizedTypeReference<LoginResponse>() {
                            });

            String cookies = response.getHeaders().getFirst(HttpHeaders.SET_COOKIE);
            if (cookies != null && cookies.contains("JSESSIONID")) {
                String jsessionId = cookies.split("JSESSIONID=")[1].split(";")[0];
                sessionManager.setSession(jsessionId);
            }

            return new BaseResponse<LoginResponse>(200, response.getBody());
        } catch (HttpClientErrorException.Unauthorized e) {
            log.info("Unauthorized access: " + e.getMessage());
            return new BaseResponse<LoginResponse>(401, null); // Atau lempar exception khusus
        } 
        
    }

    public User registration(RegistrationRequest registrationRequest) {
        return restTemplate
                .exchange(
                        url.concat("/registration"),
                        HttpMethod.POST,
                        new HttpEntity<>(registrationRequest),
                        new ParameterizedTypeReference<User>() {
                        })
                .getBody();
    }

    public String logout() {
        return restTemplate
                .exchange(
                        url.concat("/logout"),
                        HttpMethod.POST,
                        null,
                        new ParameterizedTypeReference<String>() {
                        })
                .getBody();
    }
}
