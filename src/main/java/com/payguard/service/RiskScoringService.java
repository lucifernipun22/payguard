package com.payguard.service;

import com.payguard.model.RiskRequest;
import com.payguard.model.RiskResponse;
import com.payguard.redis.RedisService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class RiskScoringService {

    private final RedisService redis;

    public RiskScoringService(RedisService redis) {
        this.redis = redis;
    }

    public RiskResponse evaluate(RiskRequest req) {
        List<String> triggeredRules = new ArrayList<>();
        int score = 0;

        // --------------------------
        // 1️⃣ Blacklist Rule
        // --------------------------
        if (redis.isBlacklisted(req.getUpiId())) {
            triggeredRules.add("BLACKLISTED_UPI");
            score += 100; // Block immediately
        }

        // --------------------------
        // 2️⃣ Amount Spike Rule
        // --------------------------
        double merchantAvg = redis.getMerchantAverage(req.getMerchantId());
        if (merchantAvg > 0 && req.getAmount() > merchantAvg * 3) { // Threshold 3x avg
            triggeredRules.add("AMOUNT_SPIKE");
            score += 50;
        }

        // --------------------------
        // 3️⃣ Velocity Rule
        // --------------------------
        // Count transactions from this device in last 60 sec
        long txnCount = redis.increment("velocity:device:" + req.getDeviceId(), 60);
        if (txnCount > 5) { // >5 txns in last minute
            triggeredRules.add("VELOCITY");
            score += 50;
        }

        // --------------------------
        // Determine Decision
        // --------------------------
        String decision;
        if (score >= 100) {
            decision = "BLOCK";
        } else if (score >= 50) {
            decision = "STEP_UP"; // e.g., additional verification
        } else {
            decision = "ALLOW";
        }

        return new RiskResponse(score, decision, triggeredRules);
    }
}
