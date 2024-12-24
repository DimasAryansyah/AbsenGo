package com.sibkm.clientapp.service;

import com.sibkm.clientapp.entity.Absensi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class AbsensiService {

    @Value("${server.base.url}/api/absensi")
    private String url;

    @Autowired
    private RestTemplate restTemplate;

    // Create Absensi
    public Absensi create(Absensi absensi) {
        return restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(absensi), Absensi.class).getBody();
    }

    // Get all Absensi
    public List<Absensi> getAll() {
        return restTemplate.exchange(url, HttpMethod.GET, null, new ParameterizedTypeReference<List<Absensi>>() {
        }).getBody();
    }

    // Get Absensi by ID
    public Absensi getById(Long id) {
        return restTemplate.exchange(url + "/" + id, HttpMethod.GET, null, Absensi.class).getBody();
    }

    // Get Absensi by Date
    public Absensi getByDate(String tanggal) {
        // Assuming your API has an endpoint to get Absensi by date
        return restTemplate.exchange(url + "/date/" + tanggal, HttpMethod.GET, null, Absensi.class).getBody();
    }

    // Update Absensi
    public Absensi update(Long id, Absensi absensiDetails) {
        HttpEntity<Absensi> request = new HttpEntity<>(absensiDetails);
        return restTemplate.exchange(url + "/" + id, HttpMethod.PUT, request, Absensi.class).getBody();
    }

    // Delete Absensi
    public void delete(Long id) {
        restTemplate.exchange(url + "/" + id, HttpMethod.DELETE, null, Void.class);
    }
}