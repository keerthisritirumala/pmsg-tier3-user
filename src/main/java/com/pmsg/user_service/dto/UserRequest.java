package com.pmsg.user_service.dto;

import java.time.LocalDate;

public class UserRequest {
    private String name;
    private String email;
    private LocalDate dob;
    private String password;
    private String mobile;
    
    public UserRequest(){

    }
    public UserRequest(String name, LocalDate dob, String email,
                       String password, String mobile) {
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.password = password;
        this.mobile = mobile;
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

    public String getPassword() {
        return password;
    }

    public String getMobile() {
        return mobile;
    }

    public void setName(String name) {
    this.name = name;
}

public void setDob(LocalDate dob) {
    this.dob = dob;
}

public void setEmail(String email) {
    this.email = email;
}

public void setPassword(String password) {
    this.password = password;
}

public void setMobile(String mobile) {
    this.mobile = mobile;
}
}
