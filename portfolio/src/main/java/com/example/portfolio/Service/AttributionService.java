package com.example.portfolio.Service;

import com.example.portfolio.Model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

// AttributionService.java
@Service
public class AttributionService {

    @Autowired
    private FallbackService fallbackService;

    public PortfolioResponse calculateAttribution(PortfolioRequest request) {
        PortfolioResponse response = new PortfolioResponse();
        response.setRequestId("ATR-" + System.currentTimeMillis());
        response.setGroupId(request.getGroupId());
        response.setStatus("success");

        Metrics metrics = new Metrics();
        metrics.setAlpha(0.25); // placeholder
        metrics.setBeta(1.05);  // placeholder

        Map<String, Attribution> breakdown = new HashMap<>();
        for (Portfolio p : request.getPortfolios()) {
            Attribution attr = new Attribution();
            attr.setContributionPct(p.getWeightPct());
            attr.setAttributionPct(p.getReturnPct());

            boolean fallbackUsed = fallbackService.applyFallbackIfNeeded(p, request.getFallback());
            attr.setFallbackUsed(fallbackUsed);

            breakdown.put(p.getId(), attr);
        }

        metrics.setReturnBreakdown(breakdown);
        response.setMetrics(metrics);
        response.setSummary("Attribution calculated with fallback where needed");

        return response;
    }
}

