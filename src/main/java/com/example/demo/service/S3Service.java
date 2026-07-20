package com.example.demo.service;

import org.springframework.web.multipart.MultipartFile;

public interface S3Service {
	public String uploadFile(MultipartFile file);
	public byte[] downloadFile(String key);
}
