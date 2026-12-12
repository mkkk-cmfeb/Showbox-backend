package com.showbox.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.showbox.dto.ScreenRequest;
import com.showbox.model.Screen;
import com.showbox.model.Theatre;
import com.showbox.repository.ScreenRepository;
import com.showbox.repository.TheatreRepository;

@Service
public class ScreenService {

	private final ScreenRepository scrn;
	private final TheatreRepository thRepo;
	
	public ScreenService(ScreenRepository scrn,TheatreRepository thRepo) {
		
		this.scrn=scrn;
		this.thRepo=thRepo;
	}
	
	public Screen addScreen(ScreenRequest req){
		
		Theatre th=thRepo.findById(req.getTheatreId()).orElseThrow(()-> new IllegalArgumentException("Theatre not found"));
		
		Screen screen=new Screen();
		screen.setScreenName(req.getScreenName());
		screen.setTheatre(th);
		return scrn.save(screen);
				
	}
	
	public List<Screen> retrieveAllFromOneTheatre(Long theatreId){
		
		
		return scrn.findByTheatre_Id(theatreId);
	}
}
