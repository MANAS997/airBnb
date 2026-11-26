package com.example.airBnb.service;

import com.example.airBnb.dto.BookingDto;
import com.example.airBnb.dto.BookingRequest;
import com.example.airBnb.dto.GuestDto;
import com.example.airBnb.dto.HotelReportDto;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

    String initiatePayments(Long bookingId);

    void cancelBooking(Long bookingId);

    String getBookingStatus(Long bookingId);

    void capturePayment(Event event);

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDto> getAllBookingsByHotelId(Long hotelId);

    List<BookingDto> getMyBookings();
}
