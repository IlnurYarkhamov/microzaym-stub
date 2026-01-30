package com.example.microzaym.service;

import com.example.microzaym.config.DelayProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


@Service
public class TransactionService {

    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    private final DelayProperties properties;

    public TransactionService(DelayProperties properties) {
        this.properties = properties;
    }

    public String deleteTransaction(String id) {
        log.info("Удаление транзакции: id={}, задержка={} сек", id, properties.getDelaySeconds());

        try {
            Thread.sleep(properties.getDelaySeconds() & 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("прерывание во время задержки");
        }

        log.info("Транзакция удалена");
        return "deleted success";
    }
}
