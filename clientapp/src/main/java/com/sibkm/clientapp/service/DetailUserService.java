package com.sibkm.clientapp.service;

import java.util.List;
//import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

//import com.sibkm.clientapp.entity.User;
import com.sibkm.clientapp.entity.DetailUser;
//import com.sibkm.clientapp.entity.DetailMbkm;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DetailUserService {

    @Value("${server.base.url}/api/detail-users")
    private String url;

    @Autowired
    private RestTemplate restTemplate;

    // Get All
    public List<DetailUser> getAll() {
        return restTemplate.exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<List<DetailUser>>() {
        })
                .getBody();
    }

    // filter role peserta
    // public List<DetailUser> getAllByRole(long idrole) {
    // List<DetailUser> allUsers = getAll();
    // return allUsers.stream()
    // .filter(detail -> detail.getUser() != null
    // && detail.getUser().getIdrole() != null
    // && detail.getUser().getIdrole().equals(idrole))
    // .collect(Collectors.toList());
    // }

}
