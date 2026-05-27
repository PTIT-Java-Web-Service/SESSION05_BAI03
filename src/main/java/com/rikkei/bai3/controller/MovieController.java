package com.rikkei.bai3.controller;

import com.rikkei.bai3.model.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie("M001", "Interstellar", "Sci-Fi"));
        movies.add(new Movie("M002", "Dune", "Sci-Fi"));
        movies.add(new Movie("M003", "The Dark Knight", "Action"));
    }

    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        return movies.stream()
                .filter(m -> m.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }

    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(required = false) String genre) {
        if (genre == null || genre.isEmpty()) {
            return movies;
        }
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}
