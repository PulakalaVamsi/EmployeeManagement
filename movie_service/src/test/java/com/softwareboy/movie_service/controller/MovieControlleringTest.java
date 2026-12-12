
package com.softwareboy.movie_service.controller;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.springframework.http.MediaType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import com.softwareboy.movie_service.Entity.Movie;
import com.softwareboy.movie_service.repository.MovieRepository;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class MovieControlleringTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    MovieRepository movieRepository;
    @BeforeEach
    void cleanup(){
        movieRepository.deleteAllInBatch();
    }

    @Test
    void giveMovie_whenCreateMovie_thenReturnedSavedMovie()
            throws Exception {

        // Given
        Movie movie = new Movie();
        movie.setName("RRR");
        movie.setDirector("Raja mouli");
        movie.setActors(List.of("Ramcharan", "Ntr", "Alia bat"));

        // When
        var response = mockMvc.perform(
                post("/movie")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(movie))
        );

        // Then
        response.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(notNullValue())))
                .andExpect(jsonPath("$.name", is(movie.getName())))
                .andExpect(jsonPath("$.director", is(movie.getDirector())))
                .andExpect(jsonPath("$.actors", is(movie.getActors())));
    }
    @Test
    void giveMovieId_whenFetchMovie_thenReturnedMovie() throws Exception{
        Movie movie = new Movie();
        movie.setName("RRR");
        movie.setDirector("Raja mouli");
        movie.setActors(List.of("Ramcharan", "Ntr", "Alia bat"));
        Movie saveMovie = movieRepository.save(movie);
        var response = mockMvc.perform(get("/movie/" + saveMovie.getId()))  ;
         
        response.andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id",is(saveMovie.getId().intValue())))
            .andExpect(jsonPath("$.name", is(movie.getName())))
            .andExpect(jsonPath("$.director", is(movie.getDirector())))
            .andExpect(jsonPath("$.actors",is(movie.getActors())));


    }
    @Test
    void giveMovie_whenUpdateMovie_thenReturnedMovie() throws Exception{
        Movie movie = new Movie();
        movie.setName("RRR");
        movie.setDirector("Raja mouli");
        movie.setActors(List.of("Ramcharan", "Ntr", "Alia bat"));
        Movie saveMovie = movieRepository.save(movie);
        Long id = saveMovie.getId();

        movie.setActors(List.of("Ramcharan", "Ntr", "Alia bat","Vamsi"));

        var response = mockMvc.perform(
                put("/movie/"+ id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(movie))
        );
         response.andDo(print())
            .andExpect(status().isOk());
        var fetchMovie = mockMvc.perform(get("/movie/"+id));
        fetchMovie.andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name", is(movie.getName())))
            .andExpect(jsonPath("$.director", is(movie.getDirector())))
            .andExpect(jsonPath("$.actors",is(movie.getActors())));

    }
    @Test
    void giveMovie_whenDeletedMovie_thenRemoveMovie() throws Exception{
        Movie movie = new Movie();
        movie.setName("RRR");
        movie.setDirector("Raja mouli");
        movie.setActors(List.of("Ramcharan", "Ntr", "Alia bat"));
        Movie saveMovie = movieRepository.save(movie);
        Long id = saveMovie.getId();
        mockMvc.perform(delete("/movie/"+id))
        .andDo(print())
        .andExpect(status().isOk());

        assertFalse(movieRepository.findById(id).isPresent());

    }
}
