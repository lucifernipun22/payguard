package com.payguard.model;
import com.payguard.redis.RedisService;

public class Rule {
    private String ruleId;
    private int riskPoints;
    private boolean enabled;
    public boolean evaluate(RiskRequest req, RedisService redis) {
        return false;
    }
    public String getRuleId() { return ruleId; }
    public int getRiskPoints() { return riskPoints; }
    public boolean isEnabled() { return enabled; }
}