package com.shuvora.exceptions.handler;

import com.shuvora.entity.Review;
import com.shuvora.exceptions.*;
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

    @ExceptionHandler(OrderException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails orderExceptionHandler(OrderException orderException, WebRequest webRequest) {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(orderException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(UserException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails userExceptionHandler(UserException userException, WebRequest webRequest) {
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(userException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(SellerReportException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails sellerExceptionHandler(SellerReportException sellerReportException, WebRequest webRequest){
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(sellerReportException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(PaymentOrderException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails PaymentOrderExceptionHandler(PaymentOrderException paymentOrderException, WebRequest webRequest){
        ErrorDetails  errorDetails = new ErrorDetails();
        errorDetails.setError(paymentOrderException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(ReviewException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails ReviewException(ReviewException reviewException, WebRequest webRequest){
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(reviewException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(CouponNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorDetails CouponNotFoundException(CouponNotFoundException couponNotFoundException, WebRequest webRequest){
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(couponNotFoundException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(HomeCategoryException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails HomeCategoryException(HomeCategoryException homeCategoryException, WebRequest webRequest){
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(homeCategoryException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }

    @ExceptionHandler(DealNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorDetails DealNotFoundExceptionHandler(DealNotFoundException dealNotFoundException, WebRequest webRequest){
        ErrorDetails errorDetails = new ErrorDetails();
        errorDetails.setError(dealNotFoundException.getMessage());
        errorDetails.setDetails(webRequest.getDescription(true));
        errorDetails.setTimestamp(LocalDateTime.now());
        return errorDetails;
    }
}
