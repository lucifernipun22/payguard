package com.payguard.controller;
import com.payguard.model.*;
import com.payguard.service.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/risk")
public class RiskController {
    private final RiskScoringService service;
    public RiskController(RiskScoringService service) {
        this.service = service;
    }
    @PostMapping("/score")
    public RiskResponse score(@RequestBody RiskRequest request) {
        return service.evaluate(request);
    }
}