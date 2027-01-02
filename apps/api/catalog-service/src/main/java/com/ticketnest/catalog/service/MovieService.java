package com.ticketnest.catalog.service;

import java.util.List;

import com.ticketnest.catalog.dto.response.MovieResponse;
import com.ticketnest.catalog.dto.request.MovieCreateRequest;
import com.ticketnest.catalog.dto.request.MovieUpdateRequest;
import com.ticketnest.catalog.dto.response.MovieCreateResponse;
import com.ticketnest.catalog.dto.response.MovieUpdateResponse;

public interface MovieService {

    MovieCreateResponse createMovie (MovieCreateRequest movieRequest);

    MovieUpdateResponse updateMovie (Long id, MovieUpdateRequest movieUpdate);

    void deleteMovie(Long id);

    List<MovieResponse> getAllMovies();

    MovieResponse getMovieById(Long id);

}
