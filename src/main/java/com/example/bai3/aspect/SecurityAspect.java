package com.example.bai3.aspect;

import com.example.bai3.annotation.RequireOtp;
import com.example.bai3.annotation.RequireManagerApproval;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Aspect
@Component
public class SecurityAspect {

    private final HttpServletRequest request;

    public SecurityAspect(HttpServletRequest request) {
        this.request = request;
    }

    // Kiểm tra OTP cho thanh toán quốc tế
    @Before("@annotation(requireOtp)")
    public void checkOtp(RequireOtp requireOtp) {
        String otp = request.getHeader("X-OTP");
        if (!Objects.equals(otp, "123456")) {
            throw new SecurityException("OTP không hợp lệ!");
        }
    }

    // Kiểm tra quyền MANAGER cho hoàn tiền
    @Before("@annotation(requireManagerApproval)")
    public void checkManager(RequireManagerApproval requireManagerApproval) {
        String role = request.getHeader("X-Role");
        if (!Objects.equals(role, "MANAGER")) {
            throw new SecurityException("Chỉ MANAGER mới được hoàn tiền!");
        }
    }
}

