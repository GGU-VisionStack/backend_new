package com.example.demo.service;


import java.util.List;
import java.util.Optional;

import com.example.demo.models.register;

public interface registerservice {
	  register saveRegister(register user);

	    List<register> getAllUsers();

	    Optional<register> getUserById(Integer id);

	    register updateRegister(register user);

	    void deleteUser(Integer id);

	    register getUserByEmail(String emailAddress);

	    boolean emailExists(String emailAddress);

	    boolean phoneExists(String phoneNumber);
	    register login(String emailAddress, String password);
}
