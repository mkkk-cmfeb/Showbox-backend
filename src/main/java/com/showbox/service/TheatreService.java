package com.showbox.service;

import org.springframework.stereotype.Service;

import com.showbox.model.Theatre;
import com.showbox.repository.TheatreRepository;

@Service
public class TheatreService {

	
	private final TheatreRepository repo;
	
	public TheatreService(TheatreRepository repo ) {
		
		this.repo=repo;
	}
	
	public Theatre saveTheatre(Theatre th) {
		
		return repo.save(th);
	}
	

}
