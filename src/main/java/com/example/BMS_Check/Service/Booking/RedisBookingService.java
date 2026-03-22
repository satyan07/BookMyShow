package com.example.BMS_Check.Service.Booking;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.BMS_Check.Enums.SeatStatus;
import com.example.BMS_Check.Model.ShowSeat;
import com.example.BMS_Check.Repository.ShowSeatRepository;
import com.example.BMS_Check.Service.Cache.CacheService;

@Service
public class RedisBookingService implements BookingService {

    ShowSeatRepository showSeatRepository;
    CacheService cacheService;

    public RedisBookingService(ShowSeatRepository showSeatRepository, CacheService redisCacheService) {
        this.showSeatRepository = showSeatRepository;
        this.cacheService = redisCacheService;

    }

    @Override
    public boolean blockSeats(long showId, List<Long> seatIds, Long userId) {
        List<ShowSeat> showSeats = showSeatRepository.findAllByShowIdAndSeatIdIn(showId, seatIds);
        for (ShowSeat seat : showSeats) {
            if (seat.getSeatStatus() == SeatStatus.BOOKED) {
                return false;
            }
        }

        for (ShowSeat showSeat : showSeats) {
            String key = "User : " + userId + "Seat " + showSeat.getSeat();
            if (this.cacheService.get(key) != null) {
                return false;
            }
        }
        System.out.println("Before aquiring locks");
        for (ShowSeat showSeat : showSeats) {
            String key = "User : " + userId + "Seat " + showSeat.getSeat();
            this.cacheService.acquireLock(key, SeatStatus.LOCKED);
        }
        System.out.println("After aquiring locks");
        return true;
    }

}
