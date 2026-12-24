package com.danielm.data_mybatis.models;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@ToString
public class UserDetails {
    private Long id;
    private Long userId;
    private String phone;
    private String email;

    public UserDetails(String phone, String email) {
        this.phone = phone;
        this.email = email;
    }
}
