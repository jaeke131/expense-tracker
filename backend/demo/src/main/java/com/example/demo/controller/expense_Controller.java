package com.example.demo.controller;

import com.example.demo.model.Expense;
import com.example.demo.controller.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")  // Base URL: localhost:8080/expenses
public class expense_Controller {

    @Autowired
    private Expense expenses;

    // GET all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return List.of(); 
    }
    //For handling a post request to make an expense 
    @PostMapping 
    public ResponseEntity<?> createExpense(@RequestBody Expense expense) { 

    
        return ResponseEntity.status(HttpStatus.CREATED).build()
    } 
} 

