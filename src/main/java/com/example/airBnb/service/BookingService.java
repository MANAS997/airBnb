package com.example.airBnb.service;

import com.example.airBnb.dto.BookingDto;
import com.example.airBnb.dto.BookingRequest;
import com.example.airBnb.dto.GuestDto;
import com.stripe.model.Event;

import java.util.List;

public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

    String initiatePayments(Long bookingId);

    void cancelBooking(Long bookingId);

    String getBookingStatus(Long bookingId);

    void capturePayment(Event event);
}
