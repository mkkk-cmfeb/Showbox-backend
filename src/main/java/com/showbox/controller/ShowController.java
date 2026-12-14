package com.showbox.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

@GetMapping("/retrieveShow/{id}")
public List<Show> retrieve(@PathVariable Long id){
	
	
	return service.showsPerScreen(id);
}



}
