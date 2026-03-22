package com.example.BMS_Check.Service.Movie;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.BMS_Check.Model.Movie;

@Service
public interface MovieService {
    public List<Movie> findAllMovies();
    public Optional<Movie> findMovieById(long id);

}
