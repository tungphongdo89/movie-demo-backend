package com.tunght.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MovieDto {
    private UUID id;
    private String title;
    private String overview;
    private String posterUrl;
    private LocalDate releaseDate;
    private Integer runtime;
    private Double rating;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<GenreDto> genres;
}
