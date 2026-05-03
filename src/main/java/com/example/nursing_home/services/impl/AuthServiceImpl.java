package com.example.nursing_home.services.impl;

import com.example.nursing_home.exception.ValidationException;
import com.example.nursing_home.model.Dto.Request.LoginRequestDTO;
import com.example.nursing_home.model.Dto.Request.RegisterRequestDTO;
import com.example.nursing_home.model.Dto.Response.LoginResponseDTO;
import com.example.nursing_home.model.Enum.UserRole;
import com.example.nursing_home.model.User;
import com.example.nursing_home.repository.UserRepository;
import com.example.nursing_home.security.JwtTokenProvider;
import com.example.nursing_home.services.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;;
import java.time.LocalDateTime;


@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public LoginResponseDTO login(LoginRequestDTO loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()));

            String token = jwtTokenProvider.generateToken(authentication);

            User user = userRepository.findByUsername(loginRequest.getUsername())
                    .orElseThrow(() -> new ValidationException("Người dùng không tồn tại"));

            // Update last login
            user.setLastLogin(LocalDateTime.now());
            userRepository.save(user);

            return LoginResponseDTO.builder()
                    .token(token)
                    .type("Bearer")
                    .userId(user.getId())
                    .username(user.getUsername())
                    .fullName(user.getFullName())
                    .email(user.getEmail())
                    .role(user.getRole().name())
                    .build();

        } catch (AuthenticationException e) {
            throw new ValidationException("Tên đăng nhập hoặc mật khẩu không chính xác");
        }
    }

    @Override
    public boolean validateToken(String token) {
        return jwtTokenProvider.validateToken(token);
    }

    @Override
    public String getUsernameFromToken(String token) {
        return jwtTokenProvider.getUsernameFromToken(token);
    }

    @Override
    public void register(RegisterRequestDTO request) {
        validateRegisterUniqueness(request);

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());
        // mặc định user đăng ký là FAMILY
        user.setRole(UserRole.FAMILY);

        userRepository.save(user);
    }
    private void validateRegisterUniqueness(RegisterRequestDTO request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ValidationException("Username '" + request.getUsername()
                    + "' đã tồn tại. Nếu bạn đã đăng ký bằng khuôn mặt, hãy sử dụng Đăng nhập khuôn mặt.");
        }

//        if (StringUtils.hasText(request.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
//            User existing = userRepository.findByEmail(request.getEmail()).orElseThrow();
//            if (!StringUtils.hasText(existing.getFaceDescriptor()) && !StringUtils.hasText(existing.getFaceToken())) {
//                throw new ValidationException("Email '" + request.getEmail()
//                        + "' đã tồn tại nhưng chưa đăng ký khuôn mặt. Vui lòng đăng ký khuôn mặt để tiếp tục.");
//            }
//            throw new ValidationException("Email '" + request.getEmail()
//                    + "' đã tồn tại. Vui lòng đăng nhập hoặc sử dụng Đăng nhập khuôn mặt.");
//        }

//        if (StringUtils.hasText(request.getPhoneNumber())
//                && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
//            User existing = userRepository.findByPhoneNumber(request.getPhoneNumber()).orElseThrow();
//            if (!StringUtils.hasText(existing.getFaceDescriptor()) && !StringUtils.hasText(existing.getFaceToken())) {
//                throw new ValidationException("Số điện thoại '" + request.getPhoneNumber()
//                        + "' đã tồn tại nhưng chưa đăng ký khuôn mặt. Vui lòng đăng ký khuôn mặt.");
//            }
//            throw new ValidationException("Số điện thoại '" + request.getPhoneNumber()
//                    + "' đã tồn tại. Vui lòng đăng nhập hoặc sử dụng Đăng nhập khuôn mặt.");
//        }
    }
}

