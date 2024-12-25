package com.sibkm.clientapp.helper;

import org.springframework.stereotype.Component;

@Component
public class SessionManager {
    private Long id_user; // Menyimpan id_user

    public Long getId_user() {
        return id_user;
    }

    public void setId_user(Long id_user) {
        this.id_user = id_user;
    }
}