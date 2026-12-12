package com.softwareboy.movie_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.softwareboy.movie_service.Entity.Movie;

public interface MovieRepository extends JpaRepository<Movie,Long> {


    
}
