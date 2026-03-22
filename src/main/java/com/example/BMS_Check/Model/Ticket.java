package com.example.BMS_Check.Model;

import java.util.List;

import com.example.BMS_Check.Enums.TicketStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Ticket extends BaseModel{
    private int amount;

    @ManyToOne
    private Person person;

    @OneToMany(mappedBy = "ticket")
    private List<ShowSeat> showSeat;

    @ManyToOne
    private Show show;

    @Enumerated(EnumType.ORDINAL)
    private TicketStatus TicketStatus;










}
