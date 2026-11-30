package com.pmsg.user_service.dto;

import java.time.LocalDate;

public class UserResponse {
    private long id;
    private String name;
    private LocalDate dob;
    private String email;
    private String mobile;

    public UserResponse(long id, String name, LocalDate dob, String email, String mobile){
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.mobile = mobile;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getEmail() {
        return email;
    }

    public String getMobile() {
        return mobile;
    }


}
