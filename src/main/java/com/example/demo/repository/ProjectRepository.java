package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.project;
import java.util.List;

import org.springframework.data.jpa.repository.Query;

@Repository
public interface ProjectRepository extends JpaRepository<project, Integer>{
    List<project> findByUserId(Integer userId);

    Long countByUserId(Integer userId);

    List<project> findTop5ByUserIdOrderByIdDesc(Integer userId);

    @Query("""
    SELECT p.buildingClassification, COUNT(p)
    FROM project p
    WHERE p.user.id = :userId
    GROUP BY p.buildingClassification
    """)
    List<Object[]> getClassificationCount(Integer userId);

    @Query("""
    SELECT COUNT(p)
    FROM project p
    WHERE p.user.id=:userId
    AND MONTH(p.createdDate)=MONTH(CURRENT_DATE)
    AND YEAR(p.createdDate)=YEAR(CURRENT_DATE)
    """)
    Long getCurrentMonthProjects(Integer userId);
}
