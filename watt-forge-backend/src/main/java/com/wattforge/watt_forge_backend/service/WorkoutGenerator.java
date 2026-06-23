package com.wattforge.watt_forge_backend.service;

import java.util.ArrayList;
import java.util.List;

import com.wattforge.watt_forge_backend.model.Workout;
import com.wattforge.watt_forge_backend.model.Interval;

public class WorkoutGenerator {
    public static Workout generateVO2Max(int duration){
        List<Interval> intervals = new ArrayList<Interval>();
        intervals.add(new Interval(900,0.6,"Warmup"));

        // duration conseillé : 3460
        int nbRepeats = 1;
        if (duration>1500){
            nbRepeats = (duration-1500)/480;
        }
        for(int i = 0; i<nbRepeats; i++){
            intervals.add(new Interval(240, 1.15,"Effort"));
            intervals.add(new Interval(240, 0.5,"Rest"));
        }
        intervals.add(new Interval(600, 0.5,"Recovery"));

        return new Workout("VO2Max", intervals);
    }

    public static Workout generateEndurance(int duration){
        List<Interval> intervals = new ArrayList<Interval>();
        intervals.add(new Interval(600,0.55,"Warmup"));

        // duration conseillé : 3900
        int nbRepeats = 1;
        if (duration>1200){
            nbRepeats = (duration-1200)/900;
        }
        for(int i = 0; i<nbRepeats; i++){
            intervals.add(new Interval(900, 0.55+(((i+1)%3)*0.05),"Endurance"));
        }
        intervals.add(new Interval(600,0.55,"Recovery"));
        return new Workout("Endurance", intervals);
    }

    public static Workout generateSeuil(int duration){
        List<Interval> intervals = new ArrayList<Interval>();
        intervals.add(new Interval(900,0.6,"Warmup"));

        // duration conseillé : 4200
        int nbRepeats = 1;
        if (duration>1500){
            nbRepeats = (duration-1500)/900;
        }
        for (int i = 0; i<nbRepeats; i++){
            intervals.add(new Interval(600,1,"Effort"));
            intervals.add(new Interval(300,0.55,"Rest"));
        }
        intervals.add(new Interval(600,0.5,"Recovery"));
        return new Workout("Seuil", intervals);
    }

    public static Workout generateForce(int duration){
        List<Interval> intervals = new ArrayList<Interval>();
        intervals.add(new Interval(900,0.6,"Warmup"));

        // duration conseillé : 4380
        int nbRepeats = 1;
        if (duration>1500){
            nbRepeats = (duration-1500)/480;
        }
        for(int i = 0; i<nbRepeats; i++){
            intervals.add(new Interval(300,0.88,"Effort"));
            intervals.add(new Interval(180,0.55,"Rest"));
        }
        intervals.add(new Interval(600,0.5,"Recovery"));
        return new Workout("Force", intervals);
    }

    public static Workout generateTestFTP(int duration){
        List<Interval> intervals = new ArrayList<Interval>();
        intervals.add(new Interval(1200,0.6,"Warmup"));
        intervals.add(new Interval(300,1.10,"Effort"));
        intervals.add(new Interval(600,0.5,"Rest"));
        intervals.add(new Interval(1200,1.0,"Effort"));
        intervals.add(new Interval(600,0.5,"Recovery"));
        return new Workout("Test FTP", intervals);
    }


}