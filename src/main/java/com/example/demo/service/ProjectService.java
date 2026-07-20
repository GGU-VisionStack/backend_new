package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.project;

public interface ProjectService {
	 project saveProject(Integer userId, project project);

	    List<project> getAllProjects();

	    List<project> getProjectsByUserId(Integer userId);

	    Long countByUserId(Integer userId);

	    List<project> getRecentProjects(Integer userId);

	    List<Object[]> getClassificationCount(Integer userId);

	    Long getCurrentMonthProjects(Integer userId);

	    Optional<project> getProjectById(Integer id, Integer requestorUserId);

	    project updateProject(Integer requestorUserId, project project);

	    void deleteProject(Integer id, Integer requestorUserId);

}
