package com.ticketnest.catalog.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public record MovieResponse(
    Long id,
    String title,
    String duration,
    String language,
    LocalDate releaseDate,
    String genre,
    String description,
    String poster_url,
    Instant createdAt,
    Instant updatedAt,
    boolean active
) { }
