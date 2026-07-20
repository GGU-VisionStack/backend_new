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
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.project;
import com.example.demo.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:4200")
public class ProjectController {
	 @Autowired
	    private ProjectService service;

	    @PostMapping
	    public project saveProject(@RequestHeader("X-User-Id") Integer userId, @RequestBody project project){
	        return service.saveProject(userId, project);
	    }

	    @GetMapping
	    public List<project> getAllProjects(){
	        return service.getAllProjects();
	    }

	    @GetMapping("/user/{userId}")
	    public List<project> getUserProjects(@PathVariable Integer userId){
	        return service.getProjectsByUserId(userId);
	    }

	    @GetMapping("/user/{userId}/count")
	    public Long getProjectCount(@PathVariable Integer userId) {
	        return service.countByUserId(userId);
	    }

	    @GetMapping("/user/{userId}/recent")
	    public List<project> getRecentProjects(@PathVariable Integer userId) {
	        return service.getRecentProjects(userId);
	    }

	    @GetMapping("/user/{userId}/classification")
	    public List<Object[]> getClassificationCount(@PathVariable Integer userId) {
	        return service.getClassificationCount(userId);
	    }

	    @GetMapping("/user/{userId}/current-month")
	    public Long getCurrentMonthProjects(@PathVariable Integer userId) {
	        return service.getCurrentMonthProjects(userId);
	    }

	    @GetMapping("/{id}")
	    public Optional<project> getProjectById(@PathVariable Integer id, @RequestHeader("X-User-Id") Integer userId){
	        return service.getProjectById(id, userId);
	    }

	    @PutMapping("/{id}")
	    public project updateProject(@PathVariable Integer id,
	                                 @RequestHeader("X-User-Id") Integer userId,
	                                 @RequestBody project project){

	        project.setId(id);
	        return service.updateProject(userId, project);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteProject(@PathVariable Integer id, @RequestHeader("X-User-Id") Integer userId){
	        service.deleteProject(id, userId);
	        return "Project Deleted Successfully";
	    }

}
