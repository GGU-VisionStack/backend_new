package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
public class register {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	   private Integer id;

	    private String fullName;
	    private String emailAddress;
	    private String phoneNumber;
	    private String password;
	    private String confirmPassword;
	    private String organization;
	    private String designation;
	    private String profileImageUrl;

		@OneToMany(mappedBy="user")
		@JsonIgnore
		private List<project> projects;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getFullName() {
			return fullName;
		}

		public void setFullName(String fullName) {
			this.fullName = fullName;
		}

		public String getEmailAddress() {
			return emailAddress;
		}

		public void setEmailAddress(String emailAddress) {
			this.emailAddress = emailAddress;
		}

		public String getPhoneNumber() {
			return phoneNumber;
		}

		public void setPhoneNumber(String phoneNumber) {
			this.phoneNumber = phoneNumber;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getConfirmPassword() {
			return confirmPassword;
		}

		public void setConfirmPassword(String confirmPassword) {
			this.confirmPassword = confirmPassword;
		}

		public String getOrganization() {
			return organization;
		}

		public void setOrganization(String organization) {
			this.organization = organization;
		}

		public String getDesignation() {
			return designation;
		}

		public void setDesignation(String designation) {
			this.designation = designation;
		}

		public String getProfileImageUrl() {
			return profileImageUrl;
		}

		public void setProfileImageUrl(String profileImageUrl) {
			this.profileImageUrl = profileImageUrl;
		}

		public List<project> getProjects() {
			return projects;
		}

		public void setProjects(List<project> projects) {
			this.projects = projects;
		}

		public register(Integer id, String fullName, String emailAddress, String phoneNumber, String password,
				String confirmPassword, String organization, String designation, String profileImageUrl, List<project> projects) {
			super();
			this.id = id;
			this.fullName = fullName;
			this.emailAddress = emailAddress;
			this.phoneNumber = phoneNumber;
			this.password = password;
			this.confirmPassword = confirmPassword;
			this.organization = organization;
			this.designation = designation;
			this.profileImageUrl = profileImageUrl;
			this.projects = projects;
		}

		public register(Integer id, String fullName, String emailAddress, String phoneNumber, String password,
				String confirmPassword, String organization, String designation, List<project> projects) {
			super();
			this.id = id;
			this.fullName = fullName;
			this.emailAddress = emailAddress;
			this.phoneNumber = phoneNumber;
			this.password = password;
			this.confirmPassword = confirmPassword;
			this.organization = organization;
			this.designation = designation;
			this.projects = projects;
		}

		public register() {
			super();
			// TODO Auto-generated constructor stub
		}

}
