package com.shuvora.exceptions.handler;

import com.shuvora.exceptions.CategoryNotFoundException;
import com.shuvora.exceptions.ErrorDetails;
import com.shuvora.exceptions.ProductException;
import com.shuvora.exceptions.SellerException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SellerException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails sellerExceptionHandler(SellerException sellerException, WebRequest webRequest) {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(sellerException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(ProductException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails productExceptionHandler(ProductException productException, WebRequest webRequest) {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(productException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorDetails categoryNotFoundExceptionHandler(CategoryNotFoundException  categoryNotFoundException, WebRequest webRequest) {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(categoryNotFoundException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;

    }
}
