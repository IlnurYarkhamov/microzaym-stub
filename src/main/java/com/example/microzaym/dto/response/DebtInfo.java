package com.example.microzaym.dto.response;

public class DebtInfo {

    private int sum;
    private String description;

    public DebtInfo(int sum, String description) {
        this.sum = sum;
        this.description = description;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
