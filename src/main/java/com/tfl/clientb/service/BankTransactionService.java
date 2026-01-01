package com.tfl.clientb.service;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.tfl.clientb.dto.TransactionRequest;
import com.tfl.clientb.util.TrxIdGenerator;
import com.tfl.clientb.util.XmlUtil;

@Service
public class BankTransactionService {
    private final ExecutorService executor = Executors.newFixedThreadPool(200);
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String SERVER_URL =
            "http://localhost:8080/server/transaction/process";

    public Map<String, String> processTransaction(TransactionRequest req) {

        String trxId = TrxIdGenerator.generate();

        executor.submit(() -> {
            try {
                String xml = XmlUtil.convertToXml(req, trxId, "BANK_B");
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_XML);
                restTemplate.postForEntity(
                        SERVER_URL,
                        new HttpEntity<>(xml, headers),
                        String.class
                );
            } catch (Exception ignored) {}
        });

        return Map.of(
                "trxId", trxId,
                "status", "FORWARDED",
                "message", "Transaction forwarded to server"
        );
    }
}
