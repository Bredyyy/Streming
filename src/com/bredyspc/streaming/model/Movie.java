package com.bredyspc.streaming.model;

import com.bredyspc.streaming.calculations.Classifiable;

public class Movie extends Title implements Classifiable {
    private String director;

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public int getClassification() {
        return (int)returnEvaluation() / 2;
    }
}

