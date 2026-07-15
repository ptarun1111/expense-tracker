package com.tarunpathak.expense_tracker.service;

import com.tarunpathak.expense_tracker.dto.user.LoginResponseDto;
import com.tarunpathak.expense_tracker.dto.user.UserRequestDto;
import com.tarunpathak.expense_tracker.entity.User;
import com.tarunpathak.expense_tracker.enums.UserRole;
import com.tarunpathak.expense_tracker.exception.PasswordException;
import com.tarunpathak.expense_tracker.exception.UserAlreadyExistsException;
import com.tarunpathak.expense_tracker.mapper.UserMapper;
import com.tarunpathak.expense_tracker.repository.UserRepository;
import com.tarunpathak.expense_tracker.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    public UserService(PasswordEncoder passwordEncoder, UserRepository userRepository, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public void registerUser(UserRequestDto userRequestDto) {
        User existingUser = userRepository.findByEmail(userRequestDto.getEmail());

        if (existingUser != null) {
            throw new UserAlreadyExistsException("Email already exists. Please login with email id: " + userRequestDto.getEmail());
        }

        String encryptedPassword = passwordEncoder.encode(userRequestDto.getPassword());

        userRequestDto.setPassword(encryptedPassword);

        User newUser = UserMapper.toEntity(userRequestDto);

        newUser.setRole(UserRole.USER);

        userRepository.save(newUser);
    }

    public LoginResponseDto loginUser(UserRequestDto userRequestDto) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userRequestDto.getEmail(), userRequestDto.getPassword()));

        String token = jwtService.generateToken(userRequestDto.getEmail());

        return UserMapper.toLoginResponseDto(token);

//        User existingUser = userRepository.findByEmail(userRequestDto.getEmail());
//
//        if (existingUser == null) {
//            throw new UserAlreadyExistsException("Email " + userRequestDto.getEmail() + " does not exist. Please register");
//        }
//
//        if (!passwordEncoder.matches(userRequestDto.getPassword(), existingUser.getPassword())) {
//            throw new PasswordException("Entered password is not correct");
//        }
    }
}
