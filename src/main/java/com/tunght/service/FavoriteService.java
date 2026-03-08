package com.tunght.service;

import com.tunght.dto.MovieDto;

import java.util.List;
import java.util.UUID;

public interface FavoriteService {
    void add(UUID movieId, String username);
    void remove(UUID movieId, String username);
    List<MovieDto> getMyFavorites(String username);
}
