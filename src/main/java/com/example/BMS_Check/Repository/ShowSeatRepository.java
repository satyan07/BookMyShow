package com.example.BMS_Check.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BMS_Check.Model.ShowSeat;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long>{
    List<ShowSeat> findAllByShowId(long showId);
    List<ShowSeat> findAllByShowIdAndSeatIdIn(long showId, List<Long> seatIds);
}
         