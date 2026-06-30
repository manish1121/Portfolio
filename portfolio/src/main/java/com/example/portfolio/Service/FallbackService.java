package com.example.portfolio.Service;

import com.example.portfolio.Model.Fallback;
import com.example.portfolio.Model.Portfolio;
import org.springframework.stereotype.Service;

import java.util.List;

// FallbackService.java
@Service
public class FallbackService {

    public boolean applyFallbackIfNeeded(Portfolio portfolio, List<Fallback> fallbacks) {
        for (Fallback fb : fallbacks) {
            if (fb.getPortfolioId().equals(portfolio.getId())) {
                portfolio.setReturnPct(fb.getValue());
                return true;
            }
        }
        return false;
    }
}

