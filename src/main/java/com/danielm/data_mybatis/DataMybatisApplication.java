package com.danielm.data_mybatis;

import com.danielm.data_mybatis.mappers.UserMapper;
import com.danielm.data_mybatis.models.User;
import com.danielm.data_mybatis.models.UserDetails;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.dao.DuplicateKeyException;

@SpringBootApplication
public class DataMybatisApplication {

    public static void main(String[] args) {
        SpringApplication.run(DataMybatisApplication.class, args);
    }

    @Bean
    public CommandLineRunner initialRun(UserMapper userMapper){
        return (args) -> {

            // ### Create a USER ###

            User user1 = new User("user1", "Alex", "Algo");
            try {
                userMapper.insertUser(user1);
            } catch (DuplicateKeyException e) {
                System.out.println("Username already exists!");
                throw new Exception(e);
            }

            // If userDetails are provided
            UserDetails userDetails1 = new UserDetails();
            userDetails1.setUserId(user1.getId());
            userDetails1.setEmail("alex@email.com");
            user1.setUserDetails(userDetails1);
            userMapper.insertUserDetails(userDetails1);

            System.out.println(user1);
            System.out.println("Users inserted: ".concat(user1.toString()));

            user1 = userMapper.getUserFullByUserName("user1");
            System.out.println("User's first name: " + user1.getFirstName());
            System.out.println("User's phone: " + user1.getUserDetails().getPhone());
            System.out.println("User's email: " + user1.getUserDetails().getEmail());


        };
    }

}
