package com.example.trainbooking.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.trainbooking.Entity.Booking;
import com.example.trainbooking.Entity.Train;
import com.example.trainbooking.Repository.BookingRepository;
import com.example.trainbooking.Repository.TrainRepository;

@Service
public class BookingService {
	
	private final BookingRepository bookingRepository;
	private final TrainRepository trainRepository;
	
	public BookingService(BookingRepository bookingRepository, TrainRepository trainRepository) {
		
		this.bookingRepository = bookingRepository;
		this.trainRepository = trainRepository;
		
	}
	
	public List<Booking> getAllBookings(){
		return bookingRepository.findAll();
  }
	
	public Booking BookTrain(Long trainId, Booking booking) {
		
		Train train = trainRepository.findById(trainId).orElseThrow(() ->  new RuntimeException("Train not found with ID: " + trainId));
		booking.setTrain(train);
		booking.setBookedSeats(1);
		
		return bookingRepository.save(booking);
		
		
		         
		}
		
				
	}
		

