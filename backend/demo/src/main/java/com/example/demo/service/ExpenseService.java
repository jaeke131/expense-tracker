package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.service.*;
import com.example.demo.model.*;
import com.example.demo.repository.ExpenseRepository;
@Service
public class ExpenseService {
    @Autowired
    private ExpenseRepository repo;
    public List<Expense> getAllExpenses() { return repo.findAll(); }
    public Expense getExpenseById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getExpenseById'");
    }
    public void deleteExpense(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteExpense'");
    }
    public Expense createExpense(Expense expense) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createExpense'");
    }
}
