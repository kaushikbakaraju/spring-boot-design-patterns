package com.example.designpatterns.structural.adapter.implementation;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Legacy third-party payment response — uses a different structure from our system.
 * We cannot modify this class.
 */
public class LegacyPaymentGateway {

    public Map<String, Object> processPayment(String merchantId, double amount, String cardToken) {
        Map<String, Object> legacyResponse = new HashMap<>();
        legacyResponse.put("resp_code", "00");
        legacyResponse.put("resp_msg", "APPROVED");
        legacyResponse.put("txn_ref", "TXN" + System.currentTimeMillis());
        legacyResponse.put("amt_charged", amount);
        legacyResponse.put("merchant", merchantId);
        legacyResponse.put("auth_no", "AUTH" + (int)(Math.random() * 900000 + 100000));
        legacyResponse.put("timestamp", System.currentTimeMillis());
        return legacyResponse;
    }

    public Map<String, Object> refund(String txnRef, double amount) {
        Map<String, Object> legacyResponse = new HashMap<>();
        legacyResponse.put("resp_code", "00");
        legacyResponse.put("resp_msg", "REFUND_OK");
        legacyResponse.put("orig_txn", txnRef);
        legacyResponse.put("refund_amt", amount);
        return legacyResponse;
    }
}
