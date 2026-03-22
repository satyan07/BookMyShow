package com.example.BMS_Check.Service.Movie;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.BMS_Check.Model.Movie;
import com.example.BMS_Check.Repository.MovieRepository;

@Service
public class MovieServiceImpl implements MovieService {

    MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public List<Movie> findAllMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Optional<Movie> findMovieById(long id) {
        return movieRepository.findById(id);
    }

}
