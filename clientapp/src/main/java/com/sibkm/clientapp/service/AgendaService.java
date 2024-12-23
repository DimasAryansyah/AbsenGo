package com.sibkm.clientapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.sibkm.clientapp.entity.Agenda;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AgendaService {
        @Value("${server.base.url}/api/agendas")
        private String url;

        @Autowired
        private RestTemplate restTemplate;

        // Get All
        public List<Agenda> getAll() {
                return restTemplate
                                .exchange(
                                                url,
                                                HttpMethod.GET,
                                                null,
                                                new ParameterizedTypeReference<List<Agenda>>() {
                                                })
                                .getBody();
        }

        // Region count
        // public int countRegions() {
        // return getAll().size();
        // }

        // Get By Id
        public Agenda getByid(Long id) {
                log.info("endpoint serverapp = {}", url.concat("/" + id));
                return restTemplate
                                .exchange(url.concat("/" + id), HttpMethod.GET, null, Agenda.class)
                                .getBody();
        }

        // Create
        public Agenda create(Agenda agenda) {
                return restTemplate
                                .exchange(
                                                url,
                                                HttpMethod.POST,
                                                new HttpEntity<Agenda>(agenda),
                                                new ParameterizedTypeReference<Agenda>() {
                                                })
                                .getBody();
        }

        // Update
        public Agenda update(Long id, Agenda agenda) {
                HttpEntity<Agenda> request = new HttpEntity<Agenda>(agenda);
                return restTemplate
                                .exchange(url.concat("/" + id), HttpMethod.PUT, request, Agenda.class)
                                .getBody();
        }

        // Delete
        public Agenda delete(Long id) {
                return restTemplate.exchange(url.concat("/" + id), HttpMethod.DELETE, null, Agenda.class)
                                .getBody();
        }

}
