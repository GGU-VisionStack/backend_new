package com.example.demo.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.register;
import com.example.demo.repository.registerrepository;
import com.example.demo.service.registerservice;
@Service
public class registerserviceimpl implements registerservice{
	 @Autowired
	    private registerrepository registerRepository;

	    @Override
	    public register saveRegister(register user) {
	        return registerRepository.save(user);
	    }

	    @Override
	    public List<register> getAllUsers() {
	        return registerRepository.findAll();
	    }

	    @Override
	    public Optional<register> getUserById(Integer id) {
	        return registerRepository.findById(id);
	    }

	    @Override
	    public register updateRegister(register user) {
	        return registerRepository.save(user);
	    }

	    @Override
	    public void deleteUser(Integer id) {
	        registerRepository.deleteById(id);
	    }

	    @Override
	    public register getUserByEmail(String emailAddress) {
	        return registerRepository.findByEmailAddress(emailAddress);
	    }

	    @Override
	    public boolean emailExists(String emailAddress) {
	        return registerRepository.existsByEmailAddress(emailAddress);
	    }

	    @Override
	    public boolean phoneExists(String phoneNumber) {
	        return registerRepository.existsByPhoneNumber(phoneNumber);
	    }
	    @Override
	    public register login(String emailAddress, String password) {
	        return registerRepository.findByEmailAddressAndPassword(emailAddress, password);
	    }

}
