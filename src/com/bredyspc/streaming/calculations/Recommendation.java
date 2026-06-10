package com.bredyspc.streaming.calculations;

import com.bredyspc.streaming.model.Movie;

public class Recommendation {
    private String recommendation;

    public void filter(Classifiable classifiable) {
        if (classifiable.getClassification() >= 4) {
            System.out.println("Is between the favorites at the moment");
        } else if (classifiable.getClassification() >= 2) {
            System.out.println("Is very well recommended");
        } else {
            System.out.println("Watch latter");
        }
    }
}
