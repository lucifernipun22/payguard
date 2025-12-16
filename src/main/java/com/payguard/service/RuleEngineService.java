package com.payguard.service;
import com.payguard.model.*;
import com.payguard.redis.RedisService;
import com.payguard.config.RuleLoader;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RuleEngineService {
    private final RedisService redis;
    private final List<Rule> rules;
    public RuleEngineService(RedisService redis, RuleLoader loader) {
        this.redis = redis;
        this.rules = loader.loadRules();
    }
    public int evaluateRules(RiskRequest req, List<String> triggered) {
        int score = 0;
        for (Rule r : rules) {
            if (r.isEnabled() && r.evaluate(req, redis)) {
                score += r.getRiskPoints();
                triggered.add(r.getRuleId());
            }
        }
        return Math.min(score, 100);
    }
}