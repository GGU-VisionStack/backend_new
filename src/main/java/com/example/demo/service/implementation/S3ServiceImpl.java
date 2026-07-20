package com.example.demo.service.implementation;

import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.service.S3Service;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
@Service
public class S3ServiceImpl implements S3Service{
	 @Autowired
	 
	    private S3Client s3Client;

	    @Value("${aws.bucketName}")
	    private String bucketName;

	    @Value("${aws.region}")
	    private String region;

	   
	    public String uploadFile(MultipartFile file) {

	        try {

	            String fileName =
	                    UUID.randomUUID() + "_" + file.getOriginalFilename();

	            PutObjectRequest request =
	                    PutObjectRequest.builder()
	                            .bucket(bucketName)
	                            .key(fileName)
	                            .contentType(file.getContentType())
	                            .build();

	            s3Client.putObject(
	                    request,
	                    RequestBody.fromBytes(file.getBytes()));

	            return "https://"
	                    + bucketName
	                    + ".s3."
	                    + region
	                    + ".amazonaws.com/"
	                    + fileName;

	        } catch (IOException e) {
	            throw new RuntimeException(e);
	        }
	    }

	    @Override
	    public byte[] downloadFile(String key) {
	        try {
	            GetObjectRequest request = GetObjectRequest.builder()
	                    .bucket(bucketName)
	                    .key(key)
	                    .build();
	            ResponseBytes<GetObjectResponse> objectBytes = s3Client.getObjectAsBytes(request);
	            return objectBytes.asByteArray();
	        } catch (Exception e) {
	            throw new RuntimeException("Failed to download file from S3: " + e.getMessage());
	        }
	    }
}
