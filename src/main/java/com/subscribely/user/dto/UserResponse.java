package com.subscribely.user.dto;

import com.subscribely.user.entity.User;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder 
public class UserResponse{

    private String username;
    private String email;

    public UserResponse(User user){
        this.username = user.getUsername();
        this.email = user.getEmail();
    }

}