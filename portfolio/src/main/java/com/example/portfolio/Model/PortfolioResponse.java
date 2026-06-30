package com.example.portfolio.Model;

import java.util.Map;

public class PortfolioResponse {
    private String requestId;
    private int groupId;
    private String status;
    public Metrics metrics;
    private String summary;
    // getters and setters
}

public class Metrics {
    public double getAlpha() {
        return alpha;
    }

    public void setAlpha(double alpha) {
        this.alpha = alpha;
    }

    public double getBeta() {
        return beta;
    }

    public void setBeta(double beta) {
        this.beta = beta;
    }

    public Map<String, Attribution> getReturnBreakdown() {
        return returnBreakdown;
    }

    public void setReturnBreakdown(Map<String, Attribution> returnBreakdown) {
        this.returnBreakdown = returnBreakdown;
    }

    private double alpha;
    private double beta;
    private Map<String, Attribution> returnBreakdown;
    // getters and setters
}

public class Attribution {
    public double getContributionPct() {
        return contributionPct;
    }

    public void setContributionPct(double contributionPct) {
        this.contributionPct = contributionPct;
    }

    public double getAttributionPct() {
        return attributionPct;
    }

    public void setAttributionPct(double attributionPct) {
        this.attributionPct = attributionPct;
    }

    public boolean isFallbackUsed() {
        return fallbackUsed;
    }

    public void setFallbackUsed(boolean fallbackUsed) {
        this.fallbackUsed = fallbackUsed;
    }

    private double contributionPct;
    private double attributionPct;
    private boolean fallbackUsed;
    // getters and setters
}

