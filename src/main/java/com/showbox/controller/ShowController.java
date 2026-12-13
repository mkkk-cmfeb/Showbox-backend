package com.showbox.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.showbox.dto.ShowRequest;
import com.showbox.model.Show;
import com.showbox.service.ShowService;

@RestController
public class ShowController {

     private ShowService service;
     
     public ShowController(ShowService service) {
    	 
    	 this.service=service;
     }
     
     
@PostMapping("/addShows")
public Show addShow(@RequestBody ShowRequest req) {
	
	
	return service.showAdd(req);
}
}
