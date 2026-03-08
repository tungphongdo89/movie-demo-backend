package com.tunght.repository;

import com.tunght.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MovieRepository extends JpaRepository<Movie, UUID> {
    @Query("""
        SELECT m FROM Movie m
        WHERE lower(m.title) LIKE lower(concat('%', :keyword, '%'))
           OR lower(m.overview) LIKE lower(concat('%', :keyword, '%'))
    """)
    Page<Movie> search(String keyword, Pageable pageable);
}
