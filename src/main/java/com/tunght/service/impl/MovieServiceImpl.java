package com.tunght.service.impl;

import com.tunght.common.AppConstant;
import com.tunght.dto.GenreDto;
import com.tunght.dto.MovieDto;
import com.tunght.dto.request.MovieRequest;
import com.tunght.entity.Genre;
import com.tunght.entity.Movie;
import com.tunght.exception.ResourceNotFoundException;
import com.tunght.mapper.MovieMapper;
import com.tunght.repository.GenreRepository;
import com.tunght.repository.MovieRepository;
import com.tunght.service.MovieService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;

    @Override
    public Page<MovieDto> discover(Pageable pageable) {
        log.info("[MovieServiceImpl][discover] Fetching movie list page={} size={}",
                pageable.getPageNumber(),
                pageable.getPageSize());

        return movieRepository.findAll(pageable).map(MovieMapper.INSTANCE::mapMovieEntityToDto);
    }

    @Override
    public Page<MovieDto> search(String keyword, Pageable pageable) {
        log.info("[MovieServiceImpl][search] Searching movies keyword={}", keyword);
        if (keyword == null || keyword.trim().isEmpty()) {
            return movieRepository.findAll(pageable).map(MovieMapper.INSTANCE::mapMovieEntityToDto);
        }
        return movieRepository.search(keyword, pageable).map(MovieMapper.INSTANCE::mapMovieEntityToDto);
    }

    @Override
    public MovieDto getDetail(UUID id) {
        log.info("[MovieServiceImpl][getDetail]Fetching movie detail id={}", id);
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.MOVIE_NOT_FOUND + id));
        return MovieMapper.INSTANCE.mapMovieEntityToDto(movie);
    }

    @Override
    public MovieDto create(MovieRequest movieRequest) {
        log.info("[MovieServiceImpl][create] Creating new movie title={}", movieRequest.getTitle());
        Movie movie = MovieMapper.INSTANCE.mapCreateRequestToEntity(movieRequest);

        if (movieRequest.getGenres() != null && !movieRequest.getGenres().isEmpty()) {
            List<Integer> genreIds = movieRequest.getGenres()
                    .stream()
                    .map(GenreDto::getId)
                    .toList();
            List<Genre> genres = genreRepository.findAllById(genreIds);
            movie.setGenres(genres);
        }
        Movie savedMovie = movieRepository.save(movie);
        log.info("[MovieServiceImpl][create] Movie created id={}", savedMovie.getId());
        return MovieMapper.INSTANCE.mapMovieEntityToDto(savedMovie);
    }

    @Override
    public MovieDto update(UUID id, MovieRequest request) {
        log.info("[MovieServiceImpl][update] Updating movie id={}", id);
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.MOVIE_NOT_FOUND + id));
        movie.setTitle(request.getTitle());
        movie.setOverview(request.getOverview());
        movie.setPosterUrl(request.getPosterUrl());
        movie.setReleaseDate(request.getReleaseDate());
        movie.setRuntime(request.getRuntime());
        movie.setRating(request.getRating());
        Movie updatedMovie = movieRepository.save(movie);
        log.info("[MovieServiceImpl][update] Movie updated id={}", updatedMovie.getId());
        return MovieMapper.INSTANCE.mapMovieEntityToDto(updatedMovie);
    }

    @Override
    public void delete(UUID id) {
        log.info("[MovieServiceImpl][delete] Deleting movie id={}", id);
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(AppConstant.MOVIE_NOT_FOUND + id));
        movieRepository.delete(movie);
        log.info("[MovieServiceImpl][delete] Movie deleted id={}", id);
    }
}
