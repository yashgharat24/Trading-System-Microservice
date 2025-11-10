package com.example.exception;

import com.example.entities.Company;

public class CompanyNotFoundException extends RuntimeException{
    public CompanyNotFoundException() {
    }
    public CompanyNotFoundException(String message) {super(message); }

}




