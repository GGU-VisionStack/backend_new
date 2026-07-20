package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.loginrequest;
import com.example.demo.models.register;
import com.example.demo.service.registerservice;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200/")
public class registercontroller {
	@Autowired
    private registerservice registerService;

    // Create a new user
    @PostMapping("/register")
    
    public register saveUser(@RequestBody register user) {

        // Check password and confirm password
        if (!user.getPassword().equals(user.getConfirmPassword())) {
            throw new RuntimeException("Password and Confirm Password do not match.");
        }

        // Check email already exists
        if (registerService.emailExists(user.getEmailAddress())) {
            throw new RuntimeException("Email already exists.");
        }

        // Check phone number already exists
        if (registerService.phoneExists(user.getPhoneNumber())) {
            throw new RuntimeException("Phone number already exists.");
        }

        return registerService.saveRegister(user);
    }
    // ================= LOGIN =================

    @PostMapping("/login")
    public String login(@RequestBody loginrequest request) {

        register user = registerService.login(
                request.getEmailAddress(),
                request.getPassword());

        if (user != null) {
            return "Login Successful";
        } else {
            return "Invalid Email or Password";
        }
    }
    // Get all users
    @GetMapping
    public List<register> getAllUsers() {
        return registerService.getAllUsers();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public Optional<register> getUserById(@PathVariable Integer id) {
        return registerService.getUserById(id);
    }

    // Get user by Email
    @GetMapping("/email/{email}")
    public register getUserByEmail(@PathVariable String email) {
        return registerService.getUserByEmail(email);
    }

    // Update user
    @PutMapping("/{id}")
    public register updateUser(@PathVariable Integer id, @RequestBody register user) {
        Optional<register> existingUserOpt = registerService.getUserById(id);
        if (existingUserOpt.isPresent()) {
            register existingUser = existingUserOpt.get();
            
            // Merge updated fields from request body
            if (user.getFullName() != null) existingUser.setFullName(user.getFullName());
            if (user.getEmailAddress() != null) existingUser.setEmailAddress(user.getEmailAddress());
            if (user.getPhoneNumber() != null) existingUser.setPhoneNumber(user.getPhoneNumber());
            if (user.getOrganization() != null) existingUser.setOrganization(user.getOrganization());
            if (user.getDesignation() != null) existingUser.setDesignation(user.getDesignation());
            if (user.getProfileImageUrl() != null) existingUser.setProfileImageUrl(user.getProfileImageUrl());
            
            // Preserve password if not updated
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                existingUser.setPassword(user.getPassword());
                existingUser.setConfirmPassword(user.getConfirmPassword());
            }
            
            return registerService.updateRegister(existingUser);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }

    // Delete user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {

        registerService.deleteUser(id);
        return "User deleted successfully.";
    }

	  
}
