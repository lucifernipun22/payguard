package com.payguard.config;
import com.payguard.model.Rule;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Component;
import java.io.InputStream;
import java.util.List;

@Component
public class RuleLoader {
    public List<Rule> loadRules() {
        try {
            ObjectMapper m = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream("/rules.json");
            return m.readValue(is, new TypeReference<List<Rule>>(){});
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}