package com.ticketnest.catalog.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.ticketnest.catalog.entity.MovieEntity;

public interface MovieRepository extends JpaRepository<MovieEntity, Long> {

    boolean existsByTitleIgnoreCase(String title);


}
