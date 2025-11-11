package com.example.trainbooking.Contoller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.trainbooking.Entity.Train;
import com.example.trainbooking.Service.TrainService;

@RestController
@RequestMapping("/api/trains")
@CrossOrigin(origins = "http://localhost:4200")
public class TrainContoller {
	
	private final TrainService trainService;
	
	public TrainContoller (TrainService trainService) {
		this.trainService = trainService;
		
	}
	
	@GetMapping
	public List<Train> getAllTrains(){
		return trainService.getAllTrains();
		
	}
	
	@PostMapping
	public Train addTrain (@RequestBody Train train) {
		
	return trainService.addTrain(train);
	}

}
