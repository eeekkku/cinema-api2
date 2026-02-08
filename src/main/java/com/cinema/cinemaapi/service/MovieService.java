package com.cinema.cinemaapi.service;

import model.Movie;
import org.springframework.stereotype.Service;
import com.cinema.cinemaapi.repository.MovieRepository;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie createMovie(Movie movie) {
        if (movie.getTitle() == null) throw new IllegalArgumentException("Title required");
        return movieRepository.save(movie);
    }

    public Movie getMovie(int id) {
        return movieRepository.findById(id);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public void deleteMovie(int id) {
        movieRepository.deleteById(id);
    }
}
