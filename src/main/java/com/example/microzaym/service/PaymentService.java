package com.example.microzaym.service;

import com.example.microzaym.dto.request.PaymentRequest;
import com.example.microzaym.dto.response.ContactInfo;
import com.example.microzaym.dto.response.PaymentResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);
    private final Random random = new Random();

    public PaymentResponse processPayment(PaymentRequest request, String bankCode) {

        String bankBik = generateBankBik();

        int telecomCount = calcDigitSum(bankCode);

        List<String> telecoms = generateTelecoms(telecomCount);

        ContactInfo info = new ContactInfo(
                "Name",
                telecoms
        );

        PaymentResponse response = new PaymentResponse(
                request.getTransactionId(),
                bankBik,
                "accepted",
                List.of(info)
        );

        log.info("платеж обработан: transactionId={}, status={}", response.getTransactionId(), response.getStatus());

        return response;
    }

    private List<String> generateTelecoms(int telecomCount) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < telecomCount; i++) {
            result.add(generateRandomId());
        }

        return result;
    }

    private String generateRandomId() {
        String chars = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder builder = new StringBuilder();
        int len = 5 + random.nextInt(5);
        for (int i = 0; i < len; i++) {
            builder.append(chars.charAt(random.nextInt(chars.length())));
        }
        return builder.toString();

    }

    private int calcDigitSum(String bankCode) {
        int sum = 0;
        for (char c : bankCode.toCharArray()) {
            if (Character.isDigit(c)) {
                sum += Character.getNumericValue(c);
            }
        }
        return sum;

    }

    private String generateBankBik() {

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            builder.append(random.nextInt(10));
        }
        return builder.toString();

    }

}
