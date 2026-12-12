package com.showbox.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.showbox.model.Screen;

public interface ScreenRepository extends JpaRepository<Screen,Long>{

	public List<Screen> findByTheatre_Id(Long theatreId);
}
