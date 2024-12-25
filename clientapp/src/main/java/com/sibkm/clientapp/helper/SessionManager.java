package com.sibkm.clientapp.helper;

import org.springframework.stereotype.Component;

@Component
public class SessionManager {
    private String session;

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }
}
