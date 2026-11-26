package com.example.airBnb.repository;


import com.example.airBnb.entity.Hotel;
import com.example.airBnb.entity.Inventory;
import com.example.airBnb.entity.Room;
import com.example.airBnb.entity.User;
import jakarta.persistence.LockModeType;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel,Long> {
    List<Hotel> findByOwner(User user);
}
