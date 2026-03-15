package com.bredyspc.streaming.calculations;

import com.bredyspc.streaming.model.Title;

public class TimeCalculator {
    private int totalTime;

    public int getTotalTime() {
        return totalTime;
    }

    public void addTitle(Title f) {
        totalTime += f.getDurationInMinutes();
    }
}
