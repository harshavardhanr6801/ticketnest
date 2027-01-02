package com.ticketnest.catalog.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import com.ticketnest.catalog.dto.response.MovieResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketnest.catalog.dto.request.MovieCreateRequest;
import com.ticketnest.catalog.dto.request.MovieUpdateRequest;
import com.ticketnest.catalog.dto.response.MovieCreateResponse;
import com.ticketnest.catalog.dto.response.MovieUpdateResponse;
import com.ticketnest.catalog.service.MovieService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/movie")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }


    @GetMapping
    public ResponseEntity<List<MovieResponse>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getMovie(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @PostMapping
    public ResponseEntity<MovieCreateResponse> createMovie (@Valid @RequestBody MovieCreateRequest createRequest){
        MovieCreateResponse created = movieService.createMovie(createRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieUpdateResponse> updateMovie(@PathVariable Long id,
            @Valid @RequestBody MovieUpdateRequest updateRequest) {
        MovieUpdateResponse updated = movieService.updateMovie(id, updateRequest);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }
}
