package com.example.BMS_Check.DTO;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequestDTO {
    private long showID;
    private List<Long> seatIds;
    private long userId;

}
