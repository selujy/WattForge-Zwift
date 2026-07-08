package com.wattforge.watt_forge_backend.service;

import org.springframework.stereotype.Service;

import com.wattforge.watt_forge_backend.model.Workout;
import com.wattforge.watt_forge_backend.model.Interval;

public class FitExportService implements WorkoutExporter{

    @Override
    public String export(Workout workout){
        return "FIT export not implemented yet";
    }
}