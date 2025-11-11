package com.example.trainbooking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.trainbooking.Entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

}
