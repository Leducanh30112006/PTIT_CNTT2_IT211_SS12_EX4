package com.ra.ptit_cntt2_it211_ss12_ex4.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
