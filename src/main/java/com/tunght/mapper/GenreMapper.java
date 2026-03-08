package com.tunght.mapper;

import com.tunght.dto.GenreDto;
import com.tunght.entity.Genre;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface GenreMapper {
    GenreMapper INSTANCE = Mappers.getMapper(GenreMapper.class);

    GenreDto mapGenreEntityToDto(Genre genre);
}
