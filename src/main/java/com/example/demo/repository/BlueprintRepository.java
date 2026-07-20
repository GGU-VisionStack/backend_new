package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Blueprint;

@Repository
public interface BlueprintRepository extends JpaRepository<Blueprint, Integer> {

    List<Blueprint> findByUserId(Integer userId);

    List<Blueprint> findByProjectId(Integer projectId);

    @Query("SELECT b FROM Blueprint b WHERE b.project.user.id = :userId")
    List<Blueprint> findByProjectUserId(Integer userId);
}
