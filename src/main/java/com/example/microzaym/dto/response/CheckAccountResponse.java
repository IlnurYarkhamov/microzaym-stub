package com.example.microzaym.dto.response;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

public class CheckAccountResponse {

    private String account;

    // vip-client
    @JsonProperty("vip-client")
    private boolean vipClient;

    private boolean blocked;

    private String inn;

    private List<DebtInfo> debt;


    public CheckAccountResponse(String account, boolean vipClient, boolean blocked, String inn, List<DebtInfo> debt) {
        this.account = account;
        this.vipClient = vipClient;
        this.blocked = blocked;
        this.inn = inn;
        this.debt = debt;
    }


    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public boolean isVipClient() {
        return vipClient;
    }

    public void setVipClient(boolean vipClient) {
        this.vipClient = vipClient;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public String getInn() {
        return inn;
    }

    public void setInn(String inn) {
        this.inn = inn;
    }

    public List<DebtInfo> getDebt() {
        return debt;
    }

    public void setDebt(List<DebtInfo> debt) {
        this.debt = debt;
    }
}
