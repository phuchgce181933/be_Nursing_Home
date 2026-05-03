package com.example.nursing_home.controller;

import com.example.nursing_home.model.Dto.Request.LoginRequestDTO;
import com.example.nursing_home.model.Dto.Request.RegisterRequestDTO;
import com.example.nursing_home.model.Dto.Response.LoginResponseDTO;
import com.example.nursing_home.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Tag(name = "Authentication", description = "API untuk xác thực người dùng JWTAuthentication APIs")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Đăng nhập để lấy JWT token
     * POST /api/auth/login
     */
    @PostMapping("/login")
    @Operation(summary = "Đăng nhập", description = "Xác thực người dùng và nhận JWT token")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        LoginResponseDTO response = authService.login(loginRequest);

        Map<String, Object> result = new HashMap<>();
        result.put("status", 200);
        result.put("message", "Đăng nhập thành công");
        result.put("data", response);

        return ResponseEntity.ok(result);
    }

    /**
     * Kiểm tra tính hợp lệ của JWT token
     * đây là lớp bảo mật thứ 2 thực tế không cần
     * POST /api/auth/validate
     */
    @PostMapping("/validate")
    @Operation(summary = "Xác thực token", description = "Kiểm tra tính hợp lệ của JWT token")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestHeader("Authorization") String bearerToken) {
        String token = bearerToken.replace("Bearer ", "");
        boolean isValid = authService.validateToken(token);

        Map<String, Object> result = new HashMap<>();
        result.put("status", 200);
        result.put("message", isValid ? "Token hợp lệ" : "Token không hợp lệ");
        result.put("valid", isValid);

        return ResponseEntity.ok(result);
    }

    /**
     * Lấy thông tin người dùng từ token
     * GET /api/auth/me
     */
    @GetMapping("/me")
    @Operation(summary = "Lấy thông tin người dùng hiện tại", description = "Lấy thông tin người dùng dựa trên JWT token")
    public ResponseEntity<Map<String, Object>> getCurrentUser(@RequestHeader("Authorization") String bearerToken) {
        String token = bearerToken.replace("Bearer ", "");
        String username = authService.getUsernameFromToken(token);

        Map<String, Object> result = new HashMap<>();
        result.put("status", 200);
        result.put("message", "Lấy thông tin người dùng thành công");
        result.put("username", username);

        return ResponseEntity.ok(result);
    }

    /**
     * đăng ký tài khoản
     * GET /api/auth/register
     */
    @PostMapping("/register")
    @Operation(summary = "Đăng ký", description = "Tạo tài khoản người dùng mới")
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody RegisterRequestDTO request) {

        authService.register(request);

        Map<String, Object> result = new HashMap<>();
        result.put("status", 201);
        result.put("message", "Đăng ký thành công");

        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
}