package com.example.airBnb.repository;

import com.example.airBnb.entity.Booking;
import com.example.airBnb.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



public interface BookingRepository extends JpaRepository<Booking, Long> {
}
