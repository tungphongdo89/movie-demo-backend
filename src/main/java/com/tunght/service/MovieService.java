package com.tunght.service;

import com.tunght.dto.MovieDto;
import com.tunght.dto.request.MovieRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface MovieService {
    Page<MovieDto> discover(Pageable pageable);
    Page<MovieDto> search(String keyword, Pageable pageable);
    MovieDto getDetail(UUID id);
    MovieDto create(MovieRequest movieRequest);
    MovieDto update(UUID id, MovieRequest movieRequest);
    void delete(UUID id);
}
