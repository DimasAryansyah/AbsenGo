package com.sibkm.clientapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.sibkm.clientapp.entity.DetailUser;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DetailUserService {

    @Value("${server.base.url}/api/detail-users")
    private String url;

    @Autowired
    private RestTemplate restTemplate;

    // @Autowired
    // private DetailMbkmService detailMbkmService;
    // Get All
    public List<DetailUser> getAll() {
        return restTemplate.exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<List<DetailUser>>() {
        }).getBody();
    }

    // Get By Id
    public DetailUser getByid(Long id) {
        return restTemplate.exchange(url.concat("/" + id), HttpMethod.GET, null, DetailUser.class).getBody();
    }

    // update
    public DetailUser update(Long id, DetailUser detailUser) {
        HttpEntity<DetailUser> request = new HttpEntity<DetailUser>(detailUser);
        return restTemplate
                .exchange(url.concat("/" + id), HttpMethod.PUT, request, DetailUser.class)
                .getBody();
    }
}