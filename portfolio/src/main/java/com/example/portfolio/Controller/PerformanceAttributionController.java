package com.example.portfolio.Controller;

import com.example.portfolio.Model.PortfolioRequest;
import com.example.portfolio.Model.PortfolioResponse;
import com.example.portfolio.Service.AttributionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class PerformanceAttributionController {

    @Autowired
    private AttributionService attributionService;

    @PostMapping("/performanceAttribution")
    public ResponseEntity<PortfolioResponse> getAttribution(@RequestBody PortfolioRequest request) {
        PortfolioResponse response = attributionService.calculateAttribution(request);
        return ResponseEntity.ok(response);
    }
}

