package com.gulak_app.dto;

import java.util.Map;

public class AnalyticsResponseDTO {

    private String userName;
    private Map<String, Double> spending;

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public Map<String, Double> getSpending() { return spending; }
    public void setSpending(Map<String, Double> spending) { this.spending = spending; }
}