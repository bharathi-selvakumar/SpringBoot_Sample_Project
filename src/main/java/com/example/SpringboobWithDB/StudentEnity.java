package com.example.SpringboobWithDB;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
public class StudentEnity {
    @Id
//    @Column(name = "roll_no")
    private int RollNo;
    private String Name;
    private String City;
    private long Contact;
}
