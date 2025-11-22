public class User {
    package com.reco.model;

import java.util.HashMap;
import java.util.Map;

public class User {
    private final int id;
    // movieId -> rating
    private final Map<Integer, Double> ratings = new HashMap<>();

    public User(int id) { this.id = id; }
    public int getId() { return id; }

    public void addRating(int movieId, double rating) {
        ratings.put(movieId, rating);
    }

    public Map<Integer, Double> getRatings() { return ratings; }
}

}
