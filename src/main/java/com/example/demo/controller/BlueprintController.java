package com.example.demo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.BlueprintDTO;
import com.example.demo.dto.BlueprintRequest;
import com.example.demo.models.Blueprint;
import com.example.demo.models.project;
import com.example.demo.models.register;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.repository.registerrepository;
import com.example.demo.service.BlueprintService;
import com.example.demo.service.S3Service;

@RestController
@RequestMapping("/api/blueprints")
@CrossOrigin(origins="http://localhost:4200")
public class BlueprintController {

    @Autowired
    private BlueprintService blueprintService;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private registerrepository registerRepository;

    @Autowired
    private S3Service s3Service;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadBlueprint(
            @RequestHeader("X-User-Id") Integer userId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("projectId") Integer projectId,
            @RequestParam("primaryCodeScope") String primaryCodeScope,
            @RequestParam("targetFloor") String targetFloor) {

        try {
            // Find Project
            project project = projectRepository.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found"));

            // Check ownership
            if (project.getUser() == null || !project.getUser().getId().equals(userId)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Unauthorized: You do not own this project.");
            }

            // Find User
            register user = registerRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Upload file to S3
            String s3Url = s3Service.uploadFile(file);
            String s3Key = s3Url.substring(s3Url.lastIndexOf("/") + 1);

            // Save Blueprint
            Blueprint blueprint = new Blueprint();
            blueprint.setOriginalFileName(file.getOriginalFilename());
            blueprint.setS3Url(s3Url);
            blueprint.setS3Key(s3Key);
            blueprint.setTargetProjectDirectory(project.getProjectName());
            blueprint.setPrimaryCodeScope(primaryCodeScope);
            blueprint.setTargetFloor(targetFloor);
            blueprint.setProject(project);
            blueprint.setUser(user);
            blueprint.setStatus("COMPLETED");

            Blueprint saved = blueprintService.save(blueprint);

            // Convert to DTO
            BlueprintDTO dto = convertToDTO(saved);
            return ResponseEntity.ok(dto);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Upload failed: " + e.getMessage());
        }
    }

    @GetMapping
    public List<BlueprintDTO> getBlueprints(@RequestHeader("X-User-Id") Integer userId) {
        List<Blueprint> blueprints = blueprintService.getBlueprintsByProjectUserId(userId);
        return blueprints.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/save")
    public Blueprint saveBlueprint(@RequestBody BlueprintRequest request){

        Blueprint blueprint = new Blueprint();

        blueprint.setOriginalFileName(request.getFileName());

        blueprint.setS3Url(request.getS3Url());

        blueprint.setTargetProjectDirectory(request.getTargetProjectDirectory());

        blueprint.setPrimaryCodeScope(request.getPrimaryCodeScope());

        blueprint.setTargetFloor(request.getTargetFloor());

        blueprint.setProject(
                projectRepository.findById(request.getProjectId()).get());

        blueprint.setUser(
                registerRepository.findById(request.getUserId()).get());

        return blueprintService.save(blueprint);
    }

    @GetMapping("/user/{userId}")
    public List<Blueprint> getUserBlueprints(
            @PathVariable Integer userId){

        return blueprintService.getUserBlueprints(userId);
    }

    private BlueprintDTO convertToDTO(Blueprint blueprint) {
        BlueprintDTO dto = new BlueprintDTO();
        dto.setId(blueprint.getId());
        if (blueprint.getProject() != null) {
            dto.setProjectId(blueprint.getProject().getId());
            dto.setProjectName(blueprint.getProject().getProjectName());
        }
        dto.setBlueprintFile(blueprint.getOriginalFileName());
        
        String url = blueprint.getS3Url();
        if (url != null && url.contains(".amazonaws.com/")) {
            String key = url.substring(url.lastIndexOf("/") + 1);
            dto.setS3Url("http://localhost:9091/api/image/view/" + key);
        } else {
            dto.setS3Url(url);
        }

        dto.setPrimaryCodeScope(blueprint.getPrimaryCodeScope());
        dto.setTargetFloor(blueprint.getTargetFloor());
        dto.setUploadedDate(blueprint.getUploadDate());
        dto.setStatus(blueprint.getStatus());
        return dto;
    }
}
