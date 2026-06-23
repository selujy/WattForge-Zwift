package com.wattforge.watt_forge_backend.model;

public class Interval{
    private int duration;
    private double percentageFTP;
    private String label;
    //private int ftp;

    public Interval(int duration, double percentageFTP, String label) {
        this.duration = duration;
        this.percentageFTP = percentageFTP;
        this.label = label;
        //this.ftp = ftp;
    }

    public int getDuration(){
        return this.duration;
    }

    public String getLabel(){
        return this.label;
    }

    public double getPercentageFTP(){
        return this.percentageFTP;
    }

    public int calculateWatts(int ftp){
        return (int)Math.round(ftp * percentageFTP);
    }

    public void print(int ftp){
        int minutes =  duration / 60;
        int secondes = duration % 60;
        System.out.println(minutes + "min " + secondes + "sec " + " --> " + calculateWatts(ftp) + " W");
    }

    @Override
    public String toString(){
        int minutes =  duration / 60;
        int secondes = duration % 60;
        return minutes + "min " + secondes + "sec " + " --> " + calculateWatts(240) + " W";
    }


}