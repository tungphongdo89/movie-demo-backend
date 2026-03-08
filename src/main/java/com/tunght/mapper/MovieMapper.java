package com.tunght.mapper;

import com.tunght.dto.MovieDto;
import com.tunght.dto.request.MovieRequest;
import com.tunght.entity.Movie;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MovieMapper {
    MovieMapper INSTANCE = Mappers.getMapper(MovieMapper.class);

    MovieDto mapMovieEntityToDto(Movie movie);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Movie mapCreateRequestToEntity(MovieRequest request);
}
