package com.example.BMS_Check.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BMS_Check.Model.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long>{
    Person findById(long id);

}
