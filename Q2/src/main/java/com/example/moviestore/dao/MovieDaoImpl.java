package com.example.moviestore.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.moviestore.Movie;

@Repository
public class MovieDaoImpl implements MovieDao {

    @Autowired
    private HibernateTemplate hibernateTemplate;

    @Override
    @Transactional
    public String saveMovie(Movie movie) {
        hibernateTemplate.save(movie);
        return "inserted";
    }

    @Override
    public List<Movie> getAllMovies() {
        return hibernateTemplate.loadAll(Movie.class);
    }

    @Override
    public Movie getMovieById(int id) {
        return hibernateTemplate.get(Movie.class, id);
    }

    @Override
    @Transactional
    public String updateMovie(Movie movie, int id) {
        Movie movie1 = hibernateTemplate.get(Movie.class, id);
        movie1.setMname(movie.getMname());
        movie1.setDirector(movie.getDirector());
        hibernateTemplate.update(movie1);
        return "updated";
    }

    @Override
    @Transactional
    public String deleteMovie(int id) {
        Movie movie = hibernateTemplate.get(Movie.class, id);
        hibernateTemplate.delete(movie);
        return "deleted";
    }
}
