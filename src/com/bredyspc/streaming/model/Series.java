package com.bredyspc.streaming.model;

public class Series extends Title {
        private int season;
        private int epPerSeason;
        private boolean active;
        private int minutesPerEP;

    public int getSeason() {
        return season;
    }

    public void setSeason(int season) {
        this.season = season;
    }

    public int getEpPerSeason() {
        return epPerSeason;
    }

    public void setEpPerSeason(int epPerSeason) {
        this.epPerSeason = epPerSeason;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getMinutesPerEP() {
        return minutesPerEP;
    }

    public void setMinutesPerEP(int minutesPerEP) {
        this.minutesPerEP = minutesPerEP;
    }

    @Override
    public int getDurationInMinutes() {
        return season * epPerSeason * minutesPerEP;
    }
}
