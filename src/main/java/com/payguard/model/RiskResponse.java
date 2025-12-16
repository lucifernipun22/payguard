package com.payguard.model;
import java.util.List;

public class RiskResponse {
    public int score;
    public String decision;
    public List<String> triggeredRules;
    public RiskResponse(int r, String d, List<String> t) {
        score = r; decision = d; triggeredRules = t;
    }
}