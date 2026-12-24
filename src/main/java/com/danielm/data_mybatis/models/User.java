package com.danielm.data_mybatis.models;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
//@ToString(exclude = "userDetails")
public class User {
    private String username;
    private String firstName;
    private String lastName;
    private UserDetails userDetails;

    public User(String username, String firstName, String lastName) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
    }

}
