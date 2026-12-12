package com.showbox.dto;

import java.time.LocalDateTime;

public class ShowRequest {

	private Long movie_id;
	private Long screen_id;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	
	
	public Long getMovie_id() {
		return movie_id;
	}
	public void setMovie_id(Long movie_id) {
		this.movie_id = movie_id;
	}
	public Long getScreen_id() {
		return screen_id;
	}
	public void setScreen_id(Long screen_id) {
		this.screen_id = screen_id;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public LocalDateTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}
	
	
	
}
