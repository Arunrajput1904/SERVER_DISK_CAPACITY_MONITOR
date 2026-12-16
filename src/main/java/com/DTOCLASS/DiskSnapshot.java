package com.DTOCLASS;

import java.time.LocalDate;

public class DiskSnapshot {
    LocalDate date;
    public String host;
    double usedGb;
    double totalGb;
    double inodePct;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setUsedGb(double usedGb) {
        this.usedGb = usedGb;
    }

    public void setTotalGb(double totalGb) {
        this.totalGb = totalGb;
    }

    public void setInodePct(double inodePct) {
        this.inodePct = inodePct;
    }

    public String getHost() {
        return host;
    }

    @Override
    public String toString() {
        return "DiskSnapshot{" +
                "date=" + date +
                ", host='" + host + '\'' +
                ", usedGb=" + usedGb +
                ", totalGb=" + totalGb +
                ", inodePct=" + inodePct +
                '}';
    }

    public double getUsedGb() {
        return usedGb;
    }

    public double getTotalGb() {
        return totalGb;
    }

    public double getInodePct() {
        return inodePct;
    }

    public DiskSnapshot(LocalDate date, String host, double usedGb, double totalGb, double inodePct) {
        this.date = date;
        this.host = host;
        this.usedGb = usedGb;
        this.totalGb = totalGb;
        this.inodePct = inodePct;
    }

};
