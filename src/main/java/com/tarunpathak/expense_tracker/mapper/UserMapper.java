package com.tarunpathak.expense_tracker.mapper;

import com.tarunpathak.expense_tracker.dto.user.LoginResponseDto;
import com.tarunpathak.expense_tracker.dto.user.UserRequestDto;
import com.tarunpathak.expense_tracker.entity.User;
import com.tarunpathak.expense_tracker.enums.UserRole;

public class UserMapper {

    public static User toEntity(UserRequestDto userRequestDto) {
        User user = new User();

        user.setEmail(userRequestDto.getEmail());
        user.setPassword(userRequestDto.getPassword());

        return user;
    }

    public static LoginResponseDto toLoginResponseDto(String token) {
        LoginResponseDto dto = new LoginResponseDto();
        dto.setToken(token);

        return dto;
    }
}
