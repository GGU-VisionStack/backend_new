package com.example.demo.models;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "blueprints")
public class Blueprint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "original_file_name")
    private String originalFileName;

    @Column(name = "s3_key")
    private String s3Key;

    @Column(name = "s3_url", length = 1000)
    private String s3Url;

    @Column(name = "target_project_directory")
    private String targetProjectDirectory;

    @Column(name = "primary_code_scope")
    private String primaryCodeScope;

    @Column(name = "target_floor")
    private String targetFloor;

    @Column(name = "status")
    private String status = "UPLOADED"; // UPLOADED / PROCESSING / COMPLETED

    @Column(name = "uploaded_date")
    private LocalDateTime uploadDate = LocalDateTime.now();

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name="project_id")
    private project project;

    @ManyToOne
    @JoinColumn(name="uploaded_by")
    private register user;

    public Blueprint() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getS3Key() {
        return s3Key;
    }

    public void setS3Key(String s3Key) {
        this.s3Key = s3Key;
    }

    public String getS3Url() {
        return s3Url;
    }

    public void setS3Url(String s3Url) {
        this.s3Url = s3Url;
    }

    public String getTargetProjectDirectory() {
        return targetProjectDirectory;
    }

    public void setTargetProjectDirectory(String targetProjectDirectory) {
        this.targetProjectDirectory = targetProjectDirectory;
    }

    public String getPrimaryCodeScope() {
        return primaryCodeScope;
    }

    public void setPrimaryCodeScope(String primaryCodeScope) {
        this.primaryCodeScope = primaryCodeScope;
    }

    public String getTargetFloor() {
        return targetFloor;
    }

    public void setTargetFloor(String targetFloor) {
        this.targetFloor = targetFloor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(LocalDateTime uploadDate) {
        this.uploadDate = uploadDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public project getProject() {
        return project;
    }

    public void setProject(project project) {
        this.project = project;
    }

    public register getUser() {
        return user;
    }

    public void setUser(register user) {
        this.user = user;
    }
}
