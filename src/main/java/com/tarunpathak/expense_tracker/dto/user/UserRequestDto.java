package com.tarunpathak.expense_tracker.dto.user;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto {

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Please enter a valid email id")
    private String email;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 8, message = "Password should contain atleast 8 characters")
    @Size(max = 36, message = "Password should contain at most 36 characters")
    private String password;
}
