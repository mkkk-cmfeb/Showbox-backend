package com.showbox.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.showbox.model.Movie;

public interface MovieRepository extends JpaRepository<Movie,Long>{

}
