package com.tunght.dto.request;

import com.tunght.dto.GenreDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MovieRequest {
    private String id;

    @NotBlank(message = "Title must not be blank")
    private String title;

    @NotBlank(message = "Overview must not be blank")
    private String overview;

    @NotBlank(message = "Poster URL must not be blank")
    private String posterUrl;

    @NotNull(message = "Release date must not be null")
    private LocalDate releaseDate;

    @NotNull(message = "Runtime must not be null")
    @Positive(message = "Runtime must be positive")
    private Integer runtime;

    @NotNull(message = "Rating must not be null")
    @DecimalMin(value = "0.0", message = "Rating must be >= 0")
    @DecimalMax(value = "10.0", message = "Rating must be <= 10")
    private Double rating;@NotEmpty(message = "Genres must contain at least one item")

    @NotEmpty(message = "Genres must contain at least one item")
    @Valid
    private List<GenreDto> genres;
}
