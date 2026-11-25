package com.example.airBnb.repository;


import com.example.airBnb.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryRepository,Long> {

void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
