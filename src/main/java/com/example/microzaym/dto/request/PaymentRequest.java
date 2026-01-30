package com.example.microzaym.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentRequest {

    @JsonProperty("transaction_id")
    private String transactionId;

    private Double sum;

    @JsonProperty("need_processing")
    private boolean needProcessing;

    public PaymentRequest(String transactionId, Double sum, boolean needProcessing) {
        this.transactionId = transactionId;
        this.sum = sum;
        this.needProcessing = needProcessing;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Double getSum() {
        return sum;
    }

    public void setSum(Double sum) {
        this.sum = sum;
    }

    public boolean isNeedProcessing() {
        return needProcessing;
    }

    public void setNeedProcessing(boolean needProcessing) {
        this.needProcessing = needProcessing;
    }
}
