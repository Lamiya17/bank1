package com.example.bank;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fin;
    private String mobileNumber;
    private String otp;
    private String pin;

    public Long getId() {
        return id;
    }
    public String getFin() {
        return fin;
    }
    public String getMobileNumber() {
        return mobileNumber;
    }
    public String getOtp() {
        return otp;
    }
    public String getPin() {
        return pin;
    }
    public void setFin(String fin) {
        this.fin = fin;
    }
    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
    public void setOtp(String otp) {
        this.otp = otp;}
    public void setPin(String pin) {
        this.pin = pin;}

    public void setId(Long id) {
        this.id = id;
    }
}
