package com.example.BMS_Check.Model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Person extends BaseModel{
    private String name;
    private String email;

    @OneToMany( mappedBy="person")
    private List<Ticket> tickets;


    
}
