package com.ticketnest.catalog.service.impl;

import java.time.Instant;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ticketnest.catalog.dto.request.MovieCreateRequest;
import com.ticketnest.catalog.dto.request.MovieUpdateRequest;
import com.ticketnest.catalog.dto.response.MovieCreateResponse;
import com.ticketnest.catalog.dto.response.MovieResponse;
import com.ticketnest.catalog.dto.response.MovieUpdateResponse;
import com.ticketnest.catalog.entity.MovieEntity;
import com.ticketnest.catalog.mapper.MovieMapper;
import com.ticketnest.catalog.repository.MovieRepository;
import com.ticketnest.catalog.service.MovieService;
import com.ticketnest.catalog.shared.exception.MovieAlreadyExistsException;
import com.ticketnest.catalog.shared.exception.MovieNotFoundException;

@Service
public class MovieServiceImpl implements MovieService {

    private static final Logger log = LoggerFactory.getLogger(MovieServiceImpl.class);

    private final MovieMapper movieMapper;
    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieMapper movieMapper, MovieRepository movieRepository) {
        this.movieMapper = movieMapper;
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional
    public MovieCreateResponse createMovie(MovieCreateRequest movieRequest) {

        String title = movieRequest.getTitle().trim();

        log.info("Creating movie with title='{}'", title);

        if (movieRepository.existsByTitleIgnoreCase(title)) {
            log.warn("Create failed - movie already exists with title='{}'", title);
            throw new MovieAlreadyExistsException("Movie already exists with title: " + title);
        }

        MovieEntity movieEntity = movieMapper.toEntity(movieRequest);
        movieEntity.setTitle(title);
        MovieEntity saveMovie = movieRepository.save(movieEntity);

        log.info("Movie created successfully with id={}, title='{}'", saveMovie.getId(), saveMovie.getTitle());

        return movieMapper.toCreateResponse(saveMovie);
    }

    @Override
    public MovieUpdateResponse updateMovie(Long id, MovieUpdateRequest movieUpdate) {

        log.info("Updating movie with id={}", id);

        MovieEntity movieEntity = movieRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Update failed - movie not found with id={}", id);
                    return new MovieNotFoundException("Movie not found with ID: " + id);
                });

        movieEntity.setTitle(movieUpdate.getTitle());
        movieEntity.setDuration(movieUpdate.getDuration());
        movieEntity.setLanguage(movieUpdate.getLanguage());
        movieEntity.setReleaseDate(movieUpdate.getReleaseDate());
        movieEntity.setGenre(movieUpdate.getGenre());
        movieEntity.setDescription(movieUpdate.getDescription());
        movieEntity.setPoster_url(movieUpdate.getPoster_url());
        movieEntity.setUpdatedAt(Instant.now());

        MovieEntity updateMovie = movieRepository.save(movieEntity);

        log.info("Movie updated successfully with id={}, title='{}'", updateMovie.getId(), updateMovie.getTitle());

        return movieMapper.toUpdateResponse(updateMovie);

    }

    @Override
    @Transactional
    public void deleteMovie(Long id) {

        log.info("Deleting movie with id={}", id);

        MovieEntity movieEntity = movieRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Delete failed - movie not found with id={}", id);
                    return new MovieNotFoundException("Movie not found with ID: " + id);
                });

        movieRepository.delete(movieEntity);

        log.info("Movie deleted successfully with id={}", id);

    }

    @Override
    @Transactional(readOnly = true)
    public List<MovieResponse> getAllMovies() {
        return movieRepository.findAll().stream()
                .map(movieMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovieResponse getMovieById(Long id) {
        return movieRepository.findById(id)
                .map(movieMapper::toResponse)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with ID: " + id));
    }

}
    