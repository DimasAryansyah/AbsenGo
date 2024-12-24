package com.sibkm.clientapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.sibkm.clientapp.entity.DetailAbsensi;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DetailAbsensiService {
    @Value("${server.base.url}/api/detail-absensi")
    private String url;

    @Autowired
    private RestTemplate restTemplate;

    // Get All
    public List<DetailAbsensi> getAll() {
        return restTemplate
                .exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<List<DetailAbsensi>>() {
                })
                .getBody();

    }

    // Get All by User ID
    public List<DetailAbsensi> getAllByUserId(Long id_user) {
        return restTemplate.exchange(url + "/user/" + id_user, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<DetailAbsensi>>() {
                }).getBody();
    }

    // Get Absensi by ID
    // public DetailAbsensi getById(Long id) {
    // return restTemplate.exchange(url + "/" + id, HttpMethod.GET, null,
    // DetailAbsensi.class).getBody();
    // }

    // Create DetailAbsensi
    public DetailAbsensi create(DetailAbsensi detailAbsensi) {
        return restTemplate
                .exchange(url, HttpMethod.POST, new HttpEntity<>(detailAbsensi), DetailAbsensi.class)
                .getBody();
    }

}
