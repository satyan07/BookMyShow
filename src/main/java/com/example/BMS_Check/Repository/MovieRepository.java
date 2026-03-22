package com.example.BMS_Check.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BMS_Check.Model.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long>{
    
}
