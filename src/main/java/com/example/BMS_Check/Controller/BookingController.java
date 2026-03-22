package com.example.BMS_Check.Controller;

import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BMS_Check.DTO.BookingRequestDTO;
import com.example.BMS_Check.Model.Ticket;
import com.example.BMS_Check.Service.Booking.BookingService;
import com.example.BMS_Check.Service.Booking.RedisBookingService;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {

    final BookingService bookingService;

    public BookingController(RedisBookingService redisBookingService) {
        this.bookingService = redisBookingService;
    }

    @PostMapping
    public boolean blockSeat(@RequestBody BookingRequestDTO bookingRequestDTO) {
        return bookingService.blockSeats(bookingRequestDTO.getShowID(), bookingRequestDTO.getSeatIds(),
                bookingRequestDTO.getUserId());
    }

    @DeleteMapping
    public void clearAllSeatLocks() {
        bookingService.clearAllSeatLocks();
    }

    @PostMapping("/confirm")
    public Optional<Ticket> confirmBooking(@RequestBody BookingRequestDTO bookingRequestDTO) {
        return bookingService.bookTicket(bookingRequestDTO.getShowID(), bookingRequestDTO.getSeatIds(),
                bookingRequestDTO.getUserId());
    }

}
