package com.payguard.redis;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Set;

@Service
public class RedisService {
    private final StringRedisTemplate redis;

    public RedisService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    // ------------------------------
    // Increment a key with TTL (Velocity)
    // ------------------------------
    public long increment(String key, int ttlSeconds) {
        Long v = redis.opsForValue().increment(key);
        redis.expire(key, Duration.ofSeconds(ttlSeconds));
        return v == null ? 0 : v;
    }

    // ------------------------------
    // Check if a UPI is blacklisted
    // ------------------------------
    public boolean isBlacklisted(String upiId) {
        Boolean exists = redis.opsForSet().isMember("blacklist:upi", upiId);
        return exists != null && exists;
    }

    // ------------------------------
    // Get merchant average amount
    // ------------------------------
    public double getMerchantAverage(String merchantId) {
        String key = "merchant:avg:" + merchantId;
        String value = redis.opsForValue().get(key);
        if (value == null) return 0;
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // ------------------------------
    // Add UPI to blacklist
    // ------------------------------
    public void addToBlacklist(String upiId) {
        redis.opsForSet().add("blacklist:upi", upiId);
    }

    // ------------------------------
    // Get all blacklisted UPI
    // ------------------------------
    public Set<String> getAllBlacklisted() {
        return redis.opsForSet().members("blacklist:upi");
    }
}
