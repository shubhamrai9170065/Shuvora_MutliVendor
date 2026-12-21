package com.shuvora.exceptions;

public class CategoryNotFoundException extends Exception {
    public CategoryNotFoundException() {
    }
    public CategoryNotFoundException(String message) {
        super(message);
    }
}
