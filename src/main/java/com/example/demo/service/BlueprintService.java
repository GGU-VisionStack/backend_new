package com.example.demo.service;

import java.util.List;
import com.example.demo.models.Blueprint;

public interface BlueprintService {

    Blueprint save(Blueprint blueprint);

    List<Blueprint> getUserBlueprints(Integer userId);

    List<Blueprint> getBlueprintsByProjectUserId(Integer userId);
}
