package com.example.BMS_Check.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.BMS_Check.Model.ShowSeat;
import com.example.BMS_Check.Model.Ticket;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long>{
    List<ShowSeat> findAllByShowId(long showId);
    List<ShowSeat> findAllByShowIdAndSeatIdIn(long showId, List<Long> seatIds);
    
    @Modifying
    @Query("UPDATE ShowSeat s SET s.ticket = :ticket, s.seatStatus = 1 where s.id in :ids")
    int bookShowSeatBulk(@Param ("ids") List<Long> ids, @Param("ticket") Ticket ticket);
}
         