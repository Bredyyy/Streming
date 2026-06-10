package com.bredyspc.streaming.model;

import com.bredyspc.streaming.calculations.Classifiable;

public class Episode implements Classifiable {
    private int number;
    private String name;
    private Series series;

    public int getAllViewers() {
        return allViewers;
    }

    public void setAllViewers(int allViewers) {
        this.allViewers = allViewers;
    }

    private int allViewers;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Series getSeries() {
        return series;
    }

    public void setSeries(Series series) {
        this.series = series;
    }

    @Override
    public int getClassification() {
        if (allViewers > 100) {
            return 4;
        } else {
            return 2;
        }
    }
}
