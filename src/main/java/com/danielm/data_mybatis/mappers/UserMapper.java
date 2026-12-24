package com.danielm.data_mybatis.mappers;

import com.danielm.data_mybatis.models.User;
import com.danielm.data_mybatis.models.UserDetails;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.mapping.FetchType;

@Mapper
public interface UserMapper {

    @Insert("INSERT INTO dev_db.users (username, first_name, last_name) VALUES (#{username}, #{firstName}, #{lastName})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertUser(User user);

    @Insert("INSERT INTO dev_db.user_details (user_id, phone, email) VALUES (#{userId},  #{phone}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertUserDetails(UserDetails userDetails);



    @Select("SELECT * FROM dev_db.users WHERE username = #{username};")
    @Results({
                @Result(property = "firstName", column = "first_name"),
                @Result(property = "lastName", column = "last_name")
            })
    User getUserSimpleByUserName(String username);

    @Select("""
        SELECT u.id AS id,
               u.username AS username,
               u.first_name AS first_name,
               u.last_name AS last_name,
               d.id AS details_id,
               d.user_id AS details_user_id,
               d.phone AS details_phone,
               d.email AS details_email
        FROM dev_db.users u
        LEFT JOIN dev_db.user_details d ON d.user_id = u.id
        WHERE u.username = #{username}
        """)
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "username", column = "username"),
            @Result(property = "firstName", column = "first_name"),
            @Result(property = "lastName", column = "last_name"),
            @Result(property = "userDetails.id", column = "details_id"),
            @Result(property = "userDetails.userId", column = "details_user_id"),
            @Result(property = "userDetails.phone", column = "details_phone"),
            @Result(property = "userDetails.email", column = "details_email")
    })
    User getUserFullByUserName(String username);

}
