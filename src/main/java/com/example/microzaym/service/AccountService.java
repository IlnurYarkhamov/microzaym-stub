package com.example.microzaym.service;

import com.example.microzaym.dto.response.CheckAccountResponse;
import com.example.microzaym.dto.response.DebtInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AccountService {

    private static final Logger log = LoggerFactory.getLogger(AccountService.class);

    public CheckAccountResponse checkAccount(String acc, int days) {
        log.info("проверка аккаунта: acc={}, days={}", acc, days);

        String inn = acc + "111";

        boolean isVipClient = isOddLastDigit(acc);

        List<DebtInfo> debts = generateDebts(days);

        CheckAccountResponse response = new CheckAccountResponse(
                acc,
                isVipClient,
                false,
                inn,
                debts
        );

        log.info("ответ сформирован: acc={}, isVipClient={}, debts={}", acc, isVipClient, debts.size());
        return response;
    }



    private List<DebtInfo> generateDebts(int days) {
        List<DebtInfo> result = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            DebtInfo debtInfo = new DebtInfo((i + 1) * 1000, "описание " + (i + 1));
            result.add(debtInfo);
        }

        return result;
    }

    private boolean isOddLastDigit(String acc) {

        char lastChar = acc.charAt(acc.length() - 1);
        int digit = Character.getNumericValue(lastChar);
        return digit % 2 != 0;

    }

}
