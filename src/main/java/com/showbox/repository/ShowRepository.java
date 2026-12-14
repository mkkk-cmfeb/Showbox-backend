package com.showbox.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.showbox.model.Screen;
import com.showbox.model.Show;

public interface ShowRepository extends JpaRepository<Show,Long>{

	
	public List<Show> findByScreen_Id(Long screen_id);
	
	
}
