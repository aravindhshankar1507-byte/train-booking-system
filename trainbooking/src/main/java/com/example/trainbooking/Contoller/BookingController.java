package com.example.trainbooking.Contoller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.trainbooking.Entity.Booking;
import com.example.trainbooking.Service.BookingService;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "\"http://localhost:4200")
public class BookingController {
	
	 private final BookingService bookingService;
	 
	 public BookingController (BookingService bookingService) {
		 
		 this.bookingService = bookingService;
		 
	 }
	 
	 @GetMapping
	 
	 public List<Booking> getAllBookings(){
		 
		 return bookingService.getAllBookings();	
		 
	 }
	 
	 @PostMapping("/{trainId}")
	 public Booking bookTrain(@PathVariable Long trainId, @RequestBody Booking booking) {
		 return bookingService.BookTrain(trainId, booking);
	 }

}
