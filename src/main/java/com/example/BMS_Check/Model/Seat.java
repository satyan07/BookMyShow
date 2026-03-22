package com.example.BMS_Check.Model;

import com.example.BMS_Check.Enums.SeatType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Seat extends BaseModel{

    private String seatNumber;
    private int rowValue;
    private int columnValue;
    
    @Enumerated(EnumType.ORDINAL)
    private SeatType seatType;

    @ManyToOne
    @JoinColumn(name = "auditorium_id")
    private Auditorium auditorium;


}
