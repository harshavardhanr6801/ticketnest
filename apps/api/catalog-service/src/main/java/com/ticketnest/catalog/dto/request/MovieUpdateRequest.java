package com.ticketnest.catalog.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MovieUpdateRequest {

    @NotEmpty(message = "Needs a title name to register a movie")
    private String Title;

    @NotBlank(message = "Needs a duration time for a movie")
    private String Duration;

    private String language;

    @NotNull(message = "Release date is mandatory")
    private LocalDate releaseDate;

    private String Genre;

    private String Description;

    private String poster_url;

}
