package com.showbox.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.showbox.model.Movie;
import com.showbox.service.MovieService;

@RestController
public class MovieController {

	private final MovieService service;
	
	public MovieController(MovieService service) {
		
		this.service=service;
	}
	
@PostMapping("/movie")
public Movie addMovies(@RequestBody Movie mv) {
	
	return service.addMovie(mv);
}

@PostMapping("/allmovies")
public List<Movie> allMovies() {
	
	return service.showAll();
}
}
