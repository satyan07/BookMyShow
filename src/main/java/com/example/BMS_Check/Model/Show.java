package com.example.BMS_Check.Model;


import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Show extends BaseModel{
    private Date startTime;
    private Date endTime;

    @ManyToOne
    private Movie movie;

    @ManyToOne 
    private Auditorium auditorium;

    // @OneToMany (mappedBy = "show")
    // private List<ShowSeat> showSeat;




}
