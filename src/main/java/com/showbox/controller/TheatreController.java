package com.showbox.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.showbox.model.Theatre;
import com.showbox.service.TheatreService;

@RestController
public class TheatreController {
	
         private final TheatreService service;
         
         public TheatreController(TheatreService service) {
        	 
        	 this.service=service;
         }
         
@PostMapping("/theatre")
public Theatre addTheatres(@RequestBody Theatre th) {
	
	return service.saveTheatre(th);
}
}
