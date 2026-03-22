package com.example.BMS_Check.Service.Booking;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface BookingService {

    boolean blockSeats(long showId, List<Long> seatId, Long userId);



}
