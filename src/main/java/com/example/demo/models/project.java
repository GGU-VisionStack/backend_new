package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import java.time.LocalDate;

@Entity
@Table(name = "projects")
public class project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String projectName;

    private String leadArchitect;

    private String buildingClassification;

    private String targetComplianceCode;

    @ManyToOne
    @JoinColumn(name="user_id")
    private register user;

    private LocalDate createdDate;

    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDate.now();
    }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getLeadArchitect() {
		return leadArchitect;
	}

	public void setLeadArchitect(String leadArchitect) {
		this.leadArchitect = leadArchitect;
	}

	public String getBuildingClassification() {
		return buildingClassification;
	}

	public void setBuildingClassification(String buildingClassification) {
		this.buildingClassification = buildingClassification;
	}

	public String getTargetComplianceCode() {
		return targetComplianceCode;
	}

	public void setTargetComplianceCode(String targetComplianceCode) {
		this.targetComplianceCode = targetComplianceCode;
	}

	public register getUser() {
		return user;
	}

	public void setUser(register user) {
		this.user = user;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	public project(Integer id, String projectName, String leadArchitect, String buildingClassification,
			String targetComplianceCode, register user) {
		super();
		this.id = id;
		this.projectName = projectName;
		this.leadArchitect = leadArchitect;
		this.buildingClassification = buildingClassification;
		this.targetComplianceCode = targetComplianceCode;
		this.user = user;
	}

	public project() {
		super();
		// TODO Auto-generated constructor stub
	}

}
