package com.payguard.model;
import java.time.Instant;

public class RiskRequest {
    public String merchantId;
    public String txnId;
    public Double amount;
    public String upiId;
    public String deviceId;
    public String ipAddress;
    public Instant timestamp;

    // Getters
    public String getMerchantId() { return merchantId; }
    public String getTxnId() { return txnId; }
    public double getAmount() { return amount; }
    public String getUpiId() { return upiId; }
    public String getDeviceId() { return deviceId; }
    public String getIpAddress() { return ipAddress; }
    public Instant getTimestamp() { return timestamp; }

    // Setters
    public void setMerchantId(String merchantId) { this.merchantId = merchantId; }
    public void setTxnId(String txnId) { this.txnId = txnId; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setUpiId(String upiId) { this.upiId = upiId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}