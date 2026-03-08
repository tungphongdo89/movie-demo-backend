package com.tunght.service.impl;

import com.tunght.dto.MovieDto;
import com.tunght.entity.Favorite;
import com.tunght.entity.Movie;
import com.tunght.entity.User;
import com.tunght.exception.ResourceExistsException;
import com.tunght.exception.ResourceNotFoundException;
import com.tunght.mapper.MovieMapper;
import com.tunght.repository.FavoriteRepository;
import com.tunght.repository.MovieRepository;
import com.tunght.repository.UserRepository;
import com.tunght.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    @Override
    public void add(UUID movieId, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Username not found"));
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("MovieId not found"));
        favoriteRepository.findByUserIdAndMovieId(user.getId(), movieId)
                .ifPresent(f -> {
                    throw new ResourceExistsException("Already added");
                });
        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setMovie(movie);
        favoriteRepository.save(favorite);
    }

    @Override
    public void remove(UUID movieId, String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        Favorite favorite = favoriteRepository.findByUserIdAndMovieId(user.getId(), movieId).orElseThrow();
        favoriteRepository.delete(favorite);
    }

    @Override
    public List<MovieDto> getMyFavorites(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Username not found"));
        return favoriteRepository.findByUserId(user.getId())
                .stream()
                .map(Favorite::getMovie)
                .map(MovieMapper.INSTANCE::mapMovieEntityToDto)
                .toList();
    }
}
