package com.team7.TTMD.mapper;

import org.springframework.stereotype.Component;

import com.team7.TTMD.dto.UserCreateDTO;
import com.team7.TTMD.entity.User;

@Component
public class UserMapper {
	public User toEntity(UserCreateDTO dto) {
        if (dto == null) return null;
        User user = new User();
        user.setUserId(dto.getUserId());
        user.setName(dto.getUserName());
        user.setRole(dto.getRole());
        
        // Note: We map the raw password here. 
        // The UserServiceImpl will take this raw password and encode it 
        // using BCrypt before saving to the database.
        user.setPassWord(dto.getPassWord());

        return user;
	}
	
	public UserCreateDTO toDto(User user) {
        if (user == null) return null;

        UserCreateDTO dto = new UserCreateDTO();
        dto.setUserId(user.getUserId());
        dto.setUserName(user.getName());
        dto.setRole(user.getRole());
        
        // SECURITY RULE: Never send the password (even hashed) back to the UI.
        // We leave dto.setPassWord() uncalled so it remains null in the JSON.
        
        return dto;
    }
}
