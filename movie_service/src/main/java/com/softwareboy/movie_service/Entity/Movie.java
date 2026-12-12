package com.softwareboy.movie_service.Entity;
import java.util.*;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data  // we donot need to write get and setter methods so it makes code easy to understand
public class Movie {
    @Id
    @GeneratedValue
    private Long id;
     private String name;
     private String director;
     @ElementCollection
     private List<String>actors = new ArrayList<>();


    
}
