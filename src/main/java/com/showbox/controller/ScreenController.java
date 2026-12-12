package com.showbox.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.showbox.dto.ScreenRequest;
import com.showbox.model.Screen;
import com.showbox.service.ScreenService;

@RestController
public class ScreenController {


	private final ScreenService service;
	
	public ScreenController(ScreenService service) {
		
		this.service=service;
	}
	
	@PostMapping("/screen")
	public Screen addScreens(@RequestBody ScreenRequest req) {
		
		
		return service.addScreen(req);
	}
	
	@GetMapping("/screenPerTheatre/{id}")
	public List<Screen> retrieveAll(@PathVariable Long id){
		
		
		return service.retrieveAllFromOneTheatre(id);
	}
	
}
