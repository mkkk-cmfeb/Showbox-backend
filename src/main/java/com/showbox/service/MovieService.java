package com.showbox.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.showbox.model.Movie;
import com.showbox.repository.MovieRepository;

@Service
public class MovieService {

	private final MovieRepository repo;
	
	public MovieService(MovieRepository repo) {
		
		this.repo=repo;
	}
	
	public Movie addMovie(Movie mv) {
		
	  return 	repo.save(mv);
	}
	
	public List<Movie> showAll(){
		
		return repo.findAll();
	}
}
