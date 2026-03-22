package com.example.BMS_Check.Service.Booking;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.BMS_Check.Model.Ticket;

@Service
public interface BookingService {
    boolean blockSeats(long showId, List<Long> seatId, Long userId);
    void clearAllSeatLocks();
    Optional<Ticket> bookTicket( long showId, List<Long> seatIds, long userId);
}
