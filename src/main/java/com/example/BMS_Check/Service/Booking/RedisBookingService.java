package com.example.BMS_Check.Service.Booking;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.BMS_Check.Enums.SeatStatus;
import com.example.BMS_Check.Enums.TicketStatus;
import com.example.BMS_Check.Model.Person;
import com.example.BMS_Check.Model.Show;
import com.example.BMS_Check.Model.ShowSeat;
import com.example.BMS_Check.Model.Ticket;
import com.example.BMS_Check.Repository.PersonRepository;
import com.example.BMS_Check.Repository.ShowRepository;
import com.example.BMS_Check.Repository.ShowSeatRepository;
import com.example.BMS_Check.Repository.TicketRepository;
import com.example.BMS_Check.Service.Cache.CacheService;

import jakarta.transaction.Transactional;

@Service
public class RedisBookingService implements BookingService {

    ShowSeatRepository showSeatRepository;
    CacheService cacheService;
    TicketRepository ticketRepository;
    PersonRepository personRepository;
    ShowRepository showRepository;


    public RedisBookingService(ShowSeatRepository showSeatRepository, CacheService redisCacheService, PersonRepository
        personRepository, TicketRepository ticketRepository, ShowRepository showRepository) {
        this.showSeatRepository = showSeatRepository;
        this.cacheService = redisCacheService;
        this.personRepository = personRepository;
        this.ticketRepository = ticketRepository;
        this.showRepository = showRepository;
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
            String key = "User : " + userId + "Seat " + showSeat.getSeat().getId();
            if (this.cacheService.get(key) != null) {
                return false;
            }
        }
        System.out.println("Before aquiring locks");
        for (ShowSeat showSeat : showSeats) {
            String key = "User : " + userId + "Seat " + showSeat.getSeat().getId();
            this.cacheService.acquireLock(key, SeatStatus.LOCKED);
        }
        System.out.println("After aquiring locks");
        return true;
    }

    @Override
    public void clearAllSeatLocks() {
        this.cacheService.deleteAll();
    }

    @Transactional
    @Override
    public Optional<Ticket> bookTicket(long showId, List<Long> showSeatIds, long userId) {
        // In redis,check if the user has lock for the seats they are trying to book
        // generate the ticket
        for (Long showSeatId : showSeatIds) {
            String key = "User : " + userId + "Seat " + showSeatId;
            if (this.cacheService.get(key) == null) {
                return Optional.empty();
            }
        }

            // Create Ticket
            Ticket ticket = new Ticket();
            ticket.setAmount(100);

            Person user = personRepository.findById(userId);
            ticket.setPerson(user);
            Show show = showRepository.findById(showId);
            ticket.setShow(show);
            ticket.setTicketStatus(TicketStatus.BOOKED);
            ticket = ticketRepository.save(ticket);

            // Go to all the enteries of showSeats and update the status to book in one
            // query

            showSeatRepository.bookShowSeatBulk(showSeatIds, ticket);
            return Optional.of(ticket);

        }
    

}
