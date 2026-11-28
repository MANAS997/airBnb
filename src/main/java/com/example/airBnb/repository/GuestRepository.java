package com.example.airBnb.repository;

import com.example.airBnb.entity.Guest;
import com.example.airBnb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    List<Guest> findByUser(User user);
}
