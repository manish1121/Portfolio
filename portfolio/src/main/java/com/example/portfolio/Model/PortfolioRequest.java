package com.example.portfolio.Model;

import java.util.List;

// PortfolioRequest.java
public class PortfolioRequest {
    private int groupId;
    private List<Portfolio> portfolios;
    private List<Fallback> fallback;

    // getters and setters
}

public class Portfolio {
    private String id;
    private double weightPct;
    private double returnPct;
    // getters and setters
}

public class Fallback {
    private String portfolioId;
    private String method;
    private String ref;
    private double value;
    // getters and setters
}

