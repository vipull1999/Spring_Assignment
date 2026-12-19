package com.example.moviestore.service;

import java.util.List;

import com.example.moviestore.Movie;

public interface MovieService {
    String saveMovie(Movie movie);
    List<Movie> getAllMovies();
    Movie getMovieById(int id);
    String updateMovie(Movie movie, int id);
    String deleteMovie(int id);
}
