package com.wattforge.watt_forge_backend.model;

import java.util.List;


public class Workout {
    private String name;
    private List<Interval> intervals;

    public Workout(String name, List<Interval> intervals){
        this.name = name;
        this.intervals = intervals;
    }

    public String getName(){
        return this.name;
    }

    public List<Interval> getIntervals(){
        return this.intervals;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setIntervals(List<Interval> intervals){}

    public void print(int ftp){
        System.out.println(this.name);
        for (Interval i : this.intervals){
            //System.out.println(i.getDuration() + " sec : " + i.getPercentageFTP());
            i.print(ftp);
        }
    }

    public int getTotalDuration(){
        int totalDuration = 0;
        for (Interval i : this.intervals){
            totalDuration += i.getDuration();
        }
        return totalDuration;
    }

}