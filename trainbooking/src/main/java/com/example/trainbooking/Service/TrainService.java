package com.example.trainbooking.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.trainbooking.Entity.Train;
import com.example.trainbooking.Repository.TrainRepository;

@Service
public class TrainService {
	private final TrainRepository trainRepository;
	
	public TrainService (TrainRepository trainRepository) {
		this.trainRepository = trainRepository;
	}
	
	public List<Train> getAllTrains(){
		
		return trainRepository.findAll();
	}
	
	public Train addTrain(Train train) {
		return trainRepository.save(train);
	}

}
