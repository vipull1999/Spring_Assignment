package com.example.moviestore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.moviestore.Movie;
import com.example.moviestore.dao.MovieDao;

@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieDao movieDao;

    @Override
    public String saveMovie(Movie movie) {
        return movieDao.saveMovie(movie);
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieDao.getAllMovies();
    }

    @Override
    public Movie getMovieById(int id) {
        return movieDao.getMovieById(id);
    }

    @Override
    public String updateMovie(Movie movie, int id) {
        return movieDao.updateMovie(movie, id);
    }

    @Override
    public String deleteMovie(int id) {
        return movieDao.deleteMovie(id);
    }
}
