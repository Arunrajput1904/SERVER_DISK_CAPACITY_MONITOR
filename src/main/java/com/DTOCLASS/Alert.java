package com.DTOCLASS;

import java.time.LocalDate;

public class Alert {

    private LocalDate date;
    private String ruleId;
    private String host;
    private String message;

    // Constructor
    public Alert(LocalDate date, String ruleId,
                 String host, String message) {

        this.date = date;
        this.ruleId = ruleId;
        this.host = host;
        this.message = message;
    }

    // Getters
    public LocalDate getDate() {
        return date;
    }

    public String getRuleId() {
        return ruleId;
    }

    public String getHost() {
        return host;
    }

    public String getMessage() {
        return message;
    }

    // Display alert
    @Override
    public String toString() {
        return date + "  " +
               ruleId + "  " +
               host + "  " +
               message;
    }
}
