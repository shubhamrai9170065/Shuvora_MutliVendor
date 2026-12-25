package com.shuvora.controller;

import com.razorpay.RazorpayException;
import com.shuvora.entity.*;
import com.shuvora.exceptions.PaymentOrderException;
import com.shuvora.exceptions.SellerException;
import com.shuvora.exceptions.SellerReportException;
import com.shuvora.exceptions.UserException;
import com.shuvora.response.ApiResponse;
import com.shuvora.response.PaymentLinkResponse;
import com.shuvora.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final UserService userService;
    private final SellerService sellerService;
    private final SellerReportService sellerReportService;
    private final TransactionService transactionService;

    @GetMapping("/paymentId/{paymentId}")
    public ResponseEntity<ApiResponse> paymentSuccessHandler(@PathVariable String paymentId,
                                                             @RequestParam String paymentLinkId,
                                                             @RequestHeader("Authorization") String jwt) throws UserException, PaymentOrderException, RazorpayException, SellerException, SellerReportException {
        User user = userService.findUserByJwtToken(jwt);
        PaymentLinkResponse paymentLinkResponse;

        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentId(paymentLinkId);

        boolean isPaymentSuccess = paymentService.proceedPaymentOrder(paymentOrder,paymentId,paymentLinkId);

        if(isPaymentSuccess){
            for(Order order : paymentOrder.getOrders()){
                transactionService.createTransaction(order);
                Seller seller = sellerService.getSellerById(order.getSeller().getSellerId());
                SellerReport sellerReport = sellerReportService.getSellerReport(seller);
                sellerReport.setTotalOrders(sellerReport.getTotalOrders() + 1);
                sellerReport.setTotalEarnings(sellerReport.getTotalEarnings() + order.getTotalSellingPrice());
                sellerReport.setTotalSales(sellerReport.getTotalSales() + order.getOrderItems().size());
                sellerReportService.updateSellerReport(sellerReport);
            }
        }
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Payment Success");
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }
}
