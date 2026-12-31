package com.ticketnest.catalog.entity;

import java.time.LocalDate;

import com.ticketnest.catalog.shared.entity.BaseAuditingEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "movie")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MovieEntity extends BaseAuditingEntity {

    private String Title;

    private String Duration;

    private String language;

    private LocalDate releaseDate;

    private String Genre;

    private String Description;

    private String poster_url;

}
