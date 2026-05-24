package com.example.bai3.service;


import com.example.bai3.annotation.RequireOtp;
import com.example.bai3.annotation.RequireManagerApproval;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public String processDomesticPayment(double amount, String currency) {
        return "Thanh toán nội địa thành công: " + amount + " " + currency;
    }

    @RequireOtp
    public String processInternationalPayment(double amount, String currency) {
        return "Thanh toán quốc tế thành công: " + amount + " " + currency;
    }

    @RequireManagerApproval
    public String processRefund(String transactionCode, double amount) {
        return "Hoàn tiền thành công cho giao dịch " + transactionCode + " số tiền " + amount;
    }
}
