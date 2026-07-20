package com.example.demo.dto;

import java.time.LocalDateTime;

public class BlueprintDTO {
    private Integer id;
    private Integer projectId;
    private String projectName;
    private String blueprintFile;
    private String s3Url;
    private String primaryCodeScope;
    private String targetFloor;
    private LocalDateTime uploadedDate;
    private String status;

    public BlueprintDTO() {}

    public BlueprintDTO(Integer id, Integer projectId, String projectName, String blueprintFile, 
                        String s3Url, String primaryCodeScope, String targetFloor, 
                        LocalDateTime uploadedDate, String status) {
        this.id = id;
        this.projectId = projectId;
        this.projectName = projectName;
        this.blueprintFile = blueprintFile;
        this.s3Url = s3Url;
        this.primaryCodeScope = primaryCodeScope;
        this.targetFloor = targetFloor;
        this.uploadedDate = uploadedDate;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getBlueprintFile() {
        return blueprintFile;
    }

    public void setBlueprintFile(String blueprintFile) {
        this.blueprintFile = blueprintFile;
    }

    public String getS3Url() {
        return s3Url;
    }

    public void setS3Url(String s3Url) {
        this.s3Url = s3Url;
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

    public LocalDateTime getUploadedDate() {
        return uploadedDate;
    }

    public void setUploadedDate(LocalDateTime uploadedDate) {
        this.uploadedDate = uploadedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
