package com.example.demo.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.project;
import com.example.demo.models.register;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.repository.registerrepository;
import com.example.demo.service.ProjectService;
@Service
public class ProjectServiceImpl implements ProjectService{
	 @Autowired
	    private ProjectRepository repository;
	    
	 @Autowired
	    private registerrepository userRepository;

	   
	    public project saveProject(Integer userId, project project) {
	        register user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
	        project.setUser(user);
	        return repository.save(project);
	    }

	
	    public List<project> getAllProjects() {
	        return repository.findAll();
	    }

	    public List<project> getProjectsByUserId(Integer userId) {
	        return repository.findByUserId(userId);
	    }

	    public Long countByUserId(Integer userId) {
	        return repository.countByUserId(userId);
	    }

	    public List<project> getRecentProjects(Integer userId) {
	        return repository.findTop5ByUserIdOrderByIdDesc(userId);
	    }

	    public List<Object[]> getClassificationCount(Integer userId) {
	        return repository.getClassificationCount(userId);
	    }

	    public Long getCurrentMonthProjects(Integer userId) {
	        return repository.getCurrentMonthProjects(userId);
	    }

	  
	    public Optional<project> getProjectById(Integer id, Integer requestorUserId) {
	        Optional<project> proj = repository.findById(id);
	        if (proj.isPresent()) {
	            if (proj.get().getUser() == null || !proj.get().getUser().getId().equals(requestorUserId)) {
	                throw new RuntimeException("Unauthorized: You do not own this project.");
	            }
	        }
	        return proj;
	    }

	
	    public project updateProject(Integer requestorUserId, project project) {
	        Optional<project> existing = repository.findById(project.getId());
	        if (existing.isPresent()) {
	            if (existing.get().getUser() == null || !existing.get().getUser().getId().equals(requestorUserId)) {
	                throw new RuntimeException("Unauthorized: You do not own this project.");
	            }
	            project.setUser(existing.get().getUser());
	        }
	        return repository.save(project);
	    }

	
	    public void deleteProject(Integer id, Integer requestorUserId) {
	        Optional<project> existing = repository.findById(id);
	        if (existing.isPresent()) {
	            if (existing.get().getUser() == null || !existing.get().getUser().getId().equals(requestorUserId)) {
	                throw new RuntimeException("Unauthorized: You do not own this project.");
	            }
	            repository.deleteById(id);
	        }
	    }
}
