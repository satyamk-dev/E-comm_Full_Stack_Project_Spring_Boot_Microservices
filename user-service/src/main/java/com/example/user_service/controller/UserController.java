package com.example.user_service.controller;

import com.example.user_service.dto.AuthResponse;
import com.example.user_service.dto.LoginRequest;
import com.example.user_service.dto.RegisterRequest;
import com.example.user_service.dto.SendOtpRequest;
import com.example.user_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Allow frontend to call the API
@Tag(name = "User API", description = "Endpoints for user authentication and management")
public class UserController {

//    @Autowired
//    private UserService userService;

	private final UserService userService;

	UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/send-otp")
	@Operation(summary = "Send OTP", description = "Sends a 6-digit OTP to the user's mobile number")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "OTP sent successfully"),
			@ApiResponse(responseCode = "400", description = "User not found or invalid request") })
	public ResponseEntity<AuthResponse> sendOtp(@RequestBody SendOtpRequest request) {
		AuthResponse response = userService.sendOtp(request.getMobile());
		if (response.isSuccess()) {
			return ResponseEntity.ok(response);
		}
		return ResponseEntity.badRequest().body(response);
	}

	@PostMapping("/register")
	@Operation(summary = "Register User", description = "Registers a new user in the system")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "User registered successfully"),
			@ApiResponse(responseCode = "400", description = "Mobile number already registered or invalid input") })
	public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
		AuthResponse response = userService.register(request);
		if (response.isSuccess()) {
			return ResponseEntity.ok(response);
		}
		return ResponseEntity.badRequest().body(response);
	}

	@PostMapping("/login")
	@Operation(summary = "User Login", description = "Authenticates a user via mobile number, password, and OTP")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Login successful"),
			@ApiResponse(responseCode = "401", description = "Invalid credentials or expired OTP") })
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
		AuthResponse response = userService.login(request);
		if (response.isSuccess()) {
			return ResponseEntity.ok(response);
		}
		return ResponseEntity.status(401).body(response);
	}

	@PostMapping("/admin-login")
	@Operation(summary = "Admin Login", description = "Authenticates an admin bypassing the OTP requirement")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Admin login successful"),
			@ApiResponse(responseCode = "401", description = "Invalid admin credentials") })
	public ResponseEntity<AuthResponse> adminLogin(@RequestBody LoginRequest request) {
		AuthResponse response = userService.adminLogin(request);
		if (response.isSuccess()) {
			return ResponseEntity.ok(response);
		}
		return ResponseEntity.status(401).body(response);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get User by ID", description = "Retrieves user details by ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "User retrieved successfully"),
			@ApiResponse(responseCode = "404", description = "User not found") })
	public ResponseEntity<com.example.user_service.dto.UserResponse> getUserById(@PathVariable Long id) {
		return ResponseEntity.ok(userService.getUserById(id));
	}
}
