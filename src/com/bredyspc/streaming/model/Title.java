package com.bredyspc.streaming.model;

public class Title {
    private String name;
    private int releaseYear;
    private boolean includedInPlan;
    private double evaluation;
    private int numberOfEvaluation;
    private int durationInMinutes;

    public void ShowTecSpecifications() {
        System.out.println(name);
        System.out.println("Release year: " + releaseYear);

    }

    public void evaluating(double note) {
        evaluation += note;
        numberOfEvaluation++;
    }
    public double returnEvaluation() {
        return evaluation / numberOfEvaluation;
    }

    public double getEvaluation() {
        return evaluation;
    }

    public int getNumberOfEvaluation() {
        return numberOfEvaluation;
    }

    public String getName() {
        return name;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public boolean isIncludedInPlan() {
        return includedInPlan;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public void setIncludedInPlan(boolean includedInPlan) {
        this.includedInPlan = includedInPlan;
    }
}
