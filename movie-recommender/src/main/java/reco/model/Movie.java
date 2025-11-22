package com.reco.model;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Movie {
    private final int id;
    private final String title;
    private final List<String> genres;

    public Movie(int id, String title, String genresRaw) {
        this.id = id;
        this.title = title;
        this.genres = Arrays.stream(genresRaw.split("\\|"))
                            .map(String::trim)
                            .collect(Collectors.toList());
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public List<String> getGenres() { return genres; }

    @Override
    public String toString() {
        return id + " - " + title + " " + genres;
    }
}
