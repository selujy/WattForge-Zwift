package com.wattforge.watt_forge_backend.service;

import com.wattforge.watt_forge_backend.model.Workout;

public interface WorkoutExporter {

    String export(Workout workout);

}