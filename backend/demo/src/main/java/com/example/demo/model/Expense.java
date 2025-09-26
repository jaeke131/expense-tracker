package com.example.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;



@Entity
public class Expense {
	
    @Id
    private Integer id; 
    private String name; 
    private String password; 
    


}
