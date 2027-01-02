package com.ticketnest.catalog.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.ticketnest.catalog.dto.request.MovieCreateRequest;
import com.ticketnest.catalog.dto.request.MovieUpdateRequest;
import com.ticketnest.catalog.dto.response.MovieCreateResponse;
import com.ticketnest.catalog.dto.response.MovieResponse;
import com.ticketnest.catalog.dto.response.MovieUpdateResponse;
import com.ticketnest.catalog.entity.MovieEntity;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    @Mapping(target = "language", source = "language")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "active", ignore = true)
    MovieEntity toEntity(MovieCreateRequest request);

    @Mapping(target = "Title", source = "title")
    @Mapping(target = "Duration", source = "duration")
    @Mapping(target = "language", source = "language")
    @Mapping(target = "Genre", source = "genre")
    @Mapping(target = "Description", source = "description")
    @Mapping(target = "is_active", source = "active")
    MovieCreateResponse toCreateResponse(MovieEntity entity);

    @Mapping(target = "Title", source = "title")
    @Mapping(target = "Duration", source = "duration")
    @Mapping(target = "language", source = "language")
    @Mapping(target = "Genre", source = "genre")
    @Mapping(target = "Description", source = "description")
    MovieUpdateResponse toUpdateResponse(MovieEntity entity);

    @Mapping(target = "title", source = "title")
    @Mapping(target = "duration", source = "duration")
    @Mapping(target = "genre", source = "genre")
    @Mapping(target = "description", source = "description")
    MovieResponse toResponse(MovieEntity entity);

    @Mapping(target = "language", source = "language")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "active", ignore = true)
    void updateEntity(MovieUpdateRequest request, @MappingTarget MovieEntity entity);
}
