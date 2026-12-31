package com.ticketnest.catalog.service;

import com.ticketnest.catalog.dto.request.MovieCreateRequest;
import com.ticketnest.catalog.dto.request.MovieUpdateRequest;
import com.ticketnest.catalog.dto.response.MovieCreateResponse;
import com.ticketnest.catalog.dto.response.MovieUpdateResponse;

public interface MovieService {

    MovieCreateResponse createMovie (MovieCreateRequest movieRequest);

    MovieUpdateResponse updateMovie (Long id, MovieUpdateRequest movieUpdate);

    void deleteMovie(Long id);

}
