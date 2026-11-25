package com.example.airBnb.service;

import com.example.airBnb.dto.HotelDto;
import com.example.airBnb.dto.HotelPriceDto;
import com.example.airBnb.dto.HotelSearchRequest;
import com.example.airBnb.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {
    void initializeRoomForAYear(Room room);


    void deleteAllInventories(Room room);

    Page<HotelPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
