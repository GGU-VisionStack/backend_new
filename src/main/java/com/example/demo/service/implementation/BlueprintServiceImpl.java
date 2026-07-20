package com.example.demo.service.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Blueprint;
import com.example.demo.repository.BlueprintRepository;
import com.example.demo.service.BlueprintService;

@Service
public class BlueprintServiceImpl implements BlueprintService {

    @Autowired
    private BlueprintRepository repository;

    @Override
    public Blueprint save(Blueprint blueprint) {
        return repository.save(blueprint);
    }

    @Override
    public List<Blueprint> getUserBlueprints(Integer userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public List<Blueprint> getBlueprintsByProjectUserId(Integer userId) {
        return repository.findByProjectUserId(userId);
    }
}
