package com.danielm.data_mybatis.models;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@ToString
public class UserDetails {
    private String username;
    private String phone;
    private String email;

    public UserDetails(String username, String phone, String email) {
        this.username = username;
        this.phone = phone;
        this.email = email;
    }
}
