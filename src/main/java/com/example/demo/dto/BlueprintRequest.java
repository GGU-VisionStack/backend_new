package com.example.demo.dto;

public class BlueprintRequest {

    private Integer projectId;
    private Integer userId;
    private String targetProjectDirectory;
    private String primaryCodeScope;
    private String targetFloor;
    private String s3Url;
    private String fileName;

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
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

    public String getS3Url() {
        return s3Url;
    }

    public void setS3Url(String s3Url) {
        this.s3Url = s3Url;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
