package com.softwareboy.movie_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softwareboy.movie_service.repository.MovieRepository;

import jakarta.transaction.Transactional;

import com.softwareboy.movie_service.Entity.Movie;

@Service
@Transactional
public class MovieService {
 @Autowired
 private MovieRepository movierepository;

 public Movie create(Movie movie){
    if(movie == null){
        throw new RuntimeException("Invalid Movie");
    }
    return movierepository.save(movie);

 }
 public Movie read(Long id){
    return movierepository.findById(id)
    .orElseThrow(()-> new RuntimeException("Movie not found"));
 }
 public void update(Long id,Movie update){
    if(update == null || id == null){
        throw new RuntimeException("Invalid movie");
    }
    if(movierepository.existsById(id)){
        Movie movie = movierepository.getReferenceById(id);
        movie.setName(update.getName());
        movie.setActors(update.getActors());
        movie.setDirector(update.getDirector());
        movie.setActors(update.getActors());
        movierepository.save(movie);
    }else{
        throw new RuntimeException("Movie Not Found");

    }
 }
 public void delete(Long id){
    if(movierepository.existsById(id)){

        movierepository.deleteById(id);
    }else{
        throw new RuntimeException("Movie not found");
    }
    
 }
    
}
