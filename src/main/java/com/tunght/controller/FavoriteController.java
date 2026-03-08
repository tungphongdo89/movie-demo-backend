package com.tunght.controller;

import com.tunght.dto.MovieDto;
import com.tunght.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/favorites")
@RequiredArgsConstructor
public class FavoriteController {
    private final FavoriteService favoriteService;

    @PostMapping("/{movieId}")
    public void addFavorite(@PathVariable UUID movieId, Authentication authentication) {
        favoriteService.add(movieId, authentication.getName());
    }

    @DeleteMapping("/{movieId}")
    public void removeFavorite(@PathVariable UUID movieId, Authentication authentication) {
        favoriteService.remove(movieId, authentication.getName());
    }

    @GetMapping
    public List<MovieDto> myFavorites(Authentication authentication) {
        return favoriteService.getMyFavorites(authentication.getName());
    }
}
