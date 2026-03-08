package com.tunght.controller;

import com.tunght.dto.MovieDto;
import com.tunght.dto.request.MovieRequest;
import com.tunght.service.MovieService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
@Slf4j
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public ResponseEntity<Page<MovieDto>> discover(Pageable pageable) {
        return ResponseEntity.ok(movieService.discover(pageable));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<MovieDto>> search(@RequestParam String keyword, Pageable pageable) {
        return ResponseEntity.ok(movieService.search(keyword, pageable));
    }

    @GetMapping("/{id}")
    public MovieDto detail(@PathVariable UUID id) {
        return movieService.getDetail(id);
    }

    @PostMapping
    public MovieDto create(@Valid @RequestBody MovieRequest movieRequest) {
        return movieService.create(movieRequest);
    }

    @PutMapping("/{id}")
    public MovieDto update(@PathVariable @NotNull UUID id, @Valid @RequestBody MovieRequest movieRequest) {
        return movieService.update(id, movieRequest);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable @NotNull UUID id) {
        movieService.delete(id);
    }
}
