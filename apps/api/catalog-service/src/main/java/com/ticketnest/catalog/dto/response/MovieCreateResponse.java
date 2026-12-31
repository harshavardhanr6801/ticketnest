package com.ticketnest.catalog.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public record MovieCreateResponse(
    Long id,
    String Title,
    String Duration,
    String language,
    LocalDate releaseDate,
    String Genre,
    String Description,
    String poster_url,
    Instant createdAt,
    Instant updatedAt,
    boolean is_active
) { }
