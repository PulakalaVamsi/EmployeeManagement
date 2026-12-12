package com.softwareboy.movie_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softwareboy.movie_service.service.MovieService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.softwareboy.movie_service.Entity.Movie;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/movie")
@Slf4j
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping("/{id}")
    public ResponseEntity<Movie>getMovie(@PathVariable Long id) {
        Movie movie = movieService.read(id);
        log.info("Returned movie with id{}",id);
        return ResponseEntity.ok(movie);
    }
    @PostMapping
    public ResponseEntity<Movie>createMovie(@RequestBody Movie movie){
        Movie createmovie = movieService.create(movie);
        log.info("Created movie with id{}",createmovie.getId());
        return ResponseEntity.ok(createmovie);
    }
    @PutMapping("/{id}")
    public void putMovie(@PathVariable Long id, @RequestBody Movie movie) {
        
        movieService.update(id,movie);
        log.info("updated movie with id{}",id);
        
    }
    @DeleteMapping("/{id}")
    public void deleteMovie(@PathVariable Long id){
        
        movieService.delete(id);
        log.info("deleted movie with id{}",id);
    }
    

    
}
