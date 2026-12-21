package com.shuvora.exceptions;

public class SellerException extends Exception {

    private static final long serialVersionUID = 1L;

    public SellerException(String message) {
        super(message);
    }

    public SellerException() {
        super();
    }
}