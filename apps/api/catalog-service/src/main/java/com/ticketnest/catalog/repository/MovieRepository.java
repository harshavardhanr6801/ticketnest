package com.ticketnest.catalog.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ticketnest.catalog.entity.MovieEntity;

public interface MovieRepository extends JpaRepository<MovieEntity, Long> {

    boolean existsByTitleIgnoreCase(String title);

    Optional<MovieEntity> findByMovie(String Title);

    Boolean deleteByMovie(String Title);


}
