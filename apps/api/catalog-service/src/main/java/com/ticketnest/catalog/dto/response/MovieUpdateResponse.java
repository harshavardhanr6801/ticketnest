package com.ticketnest.catalog.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public record MovieUpdateResponse(
    Long id,
    String Title,
    String Duration,
    String language,
    LocalDate releaseDate,
    String Genre,
    String Description,
    String poster_url,
    Instant updatedAt
) {

}
