package com.showbox.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.showbox.dto.ShowRequest;
import com.showbox.model.Movie;
import com.showbox.model.Screen;
import com.showbox.model.Show;
import com.showbox.repository.MovieRepository;
import com.showbox.repository.ScreenRepository;
import com.showbox.repository.ShowRepository;

@Service
public class ShowService {

	
	private ShowRepository showRepo;
	private MovieRepository movieRepo;
	private ScreenRepository screenRepo;
	
	public ShowService(ShowRepository showRepo,MovieRepository movieRepo,ScreenRepository screenRepo) {
		
		this.showRepo=showRepo;
		this.movieRepo=movieRepo;
		this.screenRepo=screenRepo;
	}
	
	public Show showAdd(ShowRequest req) {
		
		Movie mv=movieRepo.findById(req.getMovie_id()) .orElseThrow(() -> new RuntimeException("Movie not found"));
		Screen scrn=screenRepo.findById(req.getScreen_id())   .orElseThrow(() -> new RuntimeException("Screen not found"));
		
		Show show=new Show();
		
		show.setMovie(mv);
		show.setScreen(scrn);
		
		show.setEndTime(req.getEndTime());
		show.setStartTime(req.getStartTime());
		
		List<Show> existingShows=showRepo.findByScreen_Id(req.getScreen_id());
		
		for(Show showExist:existingShows) {
			
			boolean condition1=show.getStartTime().isBefore(showExist.getEndTime());
			boolean condition2=show.getEndTime().isAfter(showExist.getStartTime());
			
			if(condition1 && condition2) {
				
				throw new RuntimeException("Show time already booked on this time");
			}	
		}
		
		if(show.getStartTime().isAfter(show.getEndTime())) {
			
			throw new RuntimeException("Invalid show timing");
		}
		
		showRepo.save(show);
		
		return show;
	}
	
	public List<Show> showsPerScreen(Long id){
		
		return showRepo.findByScreen_Id(id);
	}
}
