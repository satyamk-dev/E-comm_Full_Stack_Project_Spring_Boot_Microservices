package com.example.user_service.service;

import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.example.user_service.dto.AuthResponse;
import com.example.user_service.dto.LoginRequest;
import com.example.user_service.dto.RegisterRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.entity.User;
import com.example.user_service.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	// Simple in-memory store for OTPs mapped by mobile number
	private final Map<String, String> otpStorage = new ConcurrentHashMap<>();

	UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public AuthResponse register(RegisterRequest request) {
		Optional<User> existingUser = userRepository.findByMobile(request.getMobile());
		if (existingUser.isPresent()) {
			return new AuthResponse("Mobile number already registered", false);
		}

		User user = new User(request.getFullName(), request.getAge(), request.getMobile(), request.getPassword(),
				request.getLatitude(), request.getLongitude());

		userRepository.save(user);
		return new AuthResponse("User registered successfully", true);
	}

	@Override
	public AuthResponse sendOtp(String mobile) {
		Optional<User> userOptional = userRepository.findByMobile(mobile);
		if (userOptional.isEmpty()) {
			return new AuthResponse("User not found with this mobile number", false);
		}

		// Generate 6-digit OTP
		String otp = String.format("%06d", new Random().nextInt(999999));

		// Store in memory
		otpStorage.put(mobile, otp);

		// Terminal based output for demo
		System.out.println("=========================================");
		System.out.println("OTP for mobile " + mobile + " is: " + otp);
		System.out.println("=========================================");

		// Return OTP in response so it shows on the frontend for demo purposes
		return new AuthResponse("OTP sent! Your code is: " + otp, true);
	}

	@Override
	public AuthResponse login(LoginRequest request) {
		Optional<User> userOptional = userRepository.findByMobile(request.getMobile());
		if (userOptional.isPresent()) {
			User user = userOptional.get();

			// 1. Verify Password
			if (!user.getPassword().equals(request.getPassword())) {
				return new AuthResponse("Invalid password", false);
			}

			// 2. Verify OTP
			String storedOtp = otpStorage.get(request.getMobile());
			if (storedOtp == null || !storedOtp.equals(request.getOtp())) {
				return new AuthResponse("Invalid or expired OTP", false);
			}

			// If success, clear the OTP
			otpStorage.remove(request.getMobile());

			return new AuthResponse("Login successful", true);
		}
		return new AuthResponse("User not found", false);
	}

	@Override
	public AuthResponse adminLogin(LoginRequest request) {
		// Hardcoded super admin check
		if (("admin".equals(request.getMobile()) || "9999999999".equals(request.getMobile()))
				&& "admin".equals(request.getPassword())) {
			return new AuthResponse("Super Admin login successful", true);
		}

		// Or check DB bypassing OTP for demo purposes
		Optional<User> userOptional = userRepository.findByMobile(request.getMobile());
		if (userOptional.isPresent()) {
			User user = userOptional.get();
			if (user.getPassword().equals(request.getPassword())) {
				return new AuthResponse("Admin login successful", true);
			}
			return new AuthResponse("Invalid password", false);
		}
		return new AuthResponse("Invalid admin credentials", false);
	}

	@Override
	public UserResponse getUserById(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + id));
		UserResponse response = new UserResponse();
		BeanUtils.copyProperties(user, response);
		return response;
	}
}
