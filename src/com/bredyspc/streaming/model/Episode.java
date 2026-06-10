package com.bredyspc.streaming.model;

import com.bredyspc.streaming.calculations.Classifiable;

public class Episode implements Classifiable {
    private int numberOfEp;
    private Series seriesName;

    public int getAllViewers() {
        return allViewers;
    }

    public void setAllViewers(int allViewers) {
        this.allViewers = allViewers;
    }

    private int allViewers;

    public int getNumberOfEp() {
        return numberOfEp;
    }

    public void setNumberOfEp(int numberOfEp) {
        this.numberOfEp = numberOfEp;
    }

    public Series getSeriesName() {
        return seriesName;
    }

    public void setSeriesName(Series seriesName) {
        this.seriesName = seriesName;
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
