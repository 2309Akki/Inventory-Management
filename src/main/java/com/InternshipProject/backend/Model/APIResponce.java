package com.InternshipProject.backend.Model;

import lombok.Data;

@Data
public class APIResponce {

    private boolean success;
    private Object user;
    private String token;
    private String error;

    public APIResponce(boolean success, Object user, String token, String error) {
        this.success = success;
        this.user = user;
        this.token = token;
        this.error = error;
    }
}