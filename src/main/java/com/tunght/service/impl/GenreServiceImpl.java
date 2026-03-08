package com.tunght.service.impl;

import com.tunght.dto.GenreDto;
import com.tunght.entity.Genre;
import com.tunght.mapper.GenreMapper;
import com.tunght.repository.GenreRepository;
import com.tunght.service.GenreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    @Override
    public List<GenreDto> getListGenres() {
        List<Genre> genres = genreRepository.findAll();
        return genres.stream()
                .map(GenreMapper.INSTANCE::mapGenreEntityToDto)
                .toList();
    }
}
