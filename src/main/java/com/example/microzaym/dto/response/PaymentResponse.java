package com.example.microzaym.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class PaymentResponse {


    @JsonProperty("transaction_id")
    private String transactionId;

    @JsonProperty("bank_bik")
    private String bankBik;

    private String status;

    private List<ContactInfo> contact;


    public PaymentResponse(String transactionId, String bankBik, String status, List<ContactInfo> contact) {
        this.transactionId = transactionId;
        this.bankBik = bankBik;
        this.status = status;
        this.contact = contact;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getBankBik() {
        return bankBik;
    }

    public void setBankBik(String bankBik) {
        this.bankBik = bankBik;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ContactInfo> getContact() {
        return contact;
    }

    public void setContact(List<ContactInfo> contact) {
        this.contact = contact;
    }
}
