package com.example.trainbooking.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private long id;
	private String PassengerName;
	private int passengerAge;
	private int bookedSeats;
	
	@ManyToOne
	@JoinColumn(name = "train_id")
	private Train train;
	
	public Long getId() {
		return id;
	}
     
	  public String getPassengerName() {
	        return PassengerName;
	    }

	    public void setPassengerName(String passengerName) {
	        this.PassengerName = passengerName;
	    }

	    public int getPassengerAge() {
	        return passengerAge;
	    }

	    public void setPassengerAge(int passengerAge) {
	        this.passengerAge = passengerAge;
	    }

	    public int getBookedSeats() {
	        return bookedSeats;
	    }

	    public void setBookedSeats(int bookedSeats) {
	        this.bookedSeats = bookedSeats;
	    }

	    public Train getTrain() {
	        return train;
	    }

	    public void setTrain(Train train) {
	        this.train = train;
	    }
	
}
