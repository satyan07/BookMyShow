package com.example.BMS_Check.Model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
public class City extends BaseModel{
    private String name;

    @OneToMany(mappedBy = "city")
    private List<Theatre> theatres;


}
