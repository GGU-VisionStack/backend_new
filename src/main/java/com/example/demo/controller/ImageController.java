package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.service.S3Service;

@RestController
@RequestMapping("/api/image")
@CrossOrigin(origins = "http://localhost:4200/")
public class ImageController {
	@Autowired
    private S3Service service;

    @PostMapping("/upload")
    public String uploadImage(
            @RequestParam("file") MultipartFile file) {
        String s3Url = service.uploadFile(file);
        String s3Key = s3Url.substring(s3Url.lastIndexOf("/") + 1);
        return "http://localhost:9091/api/image/view/" + s3Key;
    }

    @GetMapping("/view/{key}")
    public ResponseEntity<byte[]> viewImage(@PathVariable("key") String key) {
        try {
            byte[] data = service.downloadFile(key);
            String contentType = "image/png";
            if (key.toLowerCase().endsWith(".jpg") || key.toLowerCase().endsWith(".jpeg")) {
                contentType = "image/jpeg";
            } else if (key.toLowerCase().endsWith(".gif")) {
                contentType = "image/gif";
            } else if (key.toLowerCase().endsWith(".pdf")) {
                contentType = "application/pdf";
            }
            return ResponseEntity.ok()
                    .header("Content-Type", contentType)
                    .body(data);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
