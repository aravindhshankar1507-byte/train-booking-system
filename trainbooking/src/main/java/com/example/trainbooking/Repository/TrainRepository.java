package com.example.trainbooking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.trainbooking.Entity.Train;

public interface TrainRepository extends JpaRepository<Train, Long> {

	
}
