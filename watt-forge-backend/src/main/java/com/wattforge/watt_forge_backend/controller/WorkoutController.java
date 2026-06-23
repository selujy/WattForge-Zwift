package com.wattforge.watt_forge_backend.controller;

import com.wattforge.watt_forge_backend.model.Workout;

import com.wattforge.watt_forge_backend.model.WorkoutType;
import com.wattforge.watt_forge_backend.service.WorkoutGenerator;
import com.wattforge.watt_forge_backend.model.Workout;

import com.wattforge.watt_forge_backend.service.ZwoExportService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class WorkoutController{

    private final ZwoExportService zwoExportService;

    public WorkoutController(ZwoExportService zwoExportService) {
        this.zwoExportService = zwoExportService;
    }

    @GetMapping("/workout")
    public Workout getWorkout(@RequestParam WorkoutType type, @RequestParam int duration){
        switch(type){
            case VO2MAX:
                return WorkoutGenerator.generateVO2Max(duration);
            case ENDURANCE:
                return WorkoutGenerator.generateEndurance(duration);
            case SEUIL:
                return WorkoutGenerator.generateSeuil(duration);
            case FORCE:
                return WorkoutGenerator.generateForce(duration);
            case TEST_FTP:
                return WorkoutGenerator.generateTestFTP(duration);
                default:
                    throw new IllegalArgumentException("Invalid workout type");
        }
    }

    @GetMapping("/workout/zwo")
    public ResponseEntity<String> exportZwo(
            @RequestParam WorkoutType type,
            @RequestParam int duration) {

        Workout workout = switch (type) {
            case VO2MAX -> WorkoutGenerator.generateVO2Max(duration);
            case ENDURANCE -> WorkoutGenerator.generateEndurance(duration);
            case SEUIL -> WorkoutGenerator.generateSeuil(duration);
            case FORCE -> WorkoutGenerator.generateForce(duration);
            case TEST_FTP -> WorkoutGenerator.generateTestFTP(duration);
        };

        String xml = zwoExportService.generateZwo(workout);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + workout.getName() + ".zwo\""
                )
                .header(
                        HttpHeaders.CONTENT_TYPE,
                        "application/xml"
                )
                .body(xml);
    }
}