package com.DTOCLASS;

import com.google.gson.annotations.SerializedName;

public class Rule {

    private String id;
    private String host;
    private String type;

    @SerializedName("threshold_pct")
    private Double thresholdPct;

    @SerializedName("hysteresis_pct")
    private Double hysteresisPct;

    @SerializedName("min_delta_gb")
    private Double minDeltaGb;

    @SerializedName("streak_days")
    private Integer streakDays;

    @SerializedName("lookback_days")
    private Integer lookbackDays;

    @SerializedName("max_days_left")
    private Double maxDaysLeft;

    @SerializedName("min_gap_pct")
    private Double minGapPct;

    public String getId() {
        return id;
    }

    public String getHost() {
        return host;
    }

    public String getType() {
        return type;
    }

    public Double getThresholdPct() {
        return thresholdPct;
    }

    public Double getHysteresisPct() {
        return hysteresisPct;
    }

    public Double getMinDeltaGb() {
        return minDeltaGb;
    }

    public Integer getStreakDays() {
        return streakDays;
    }

    public Integer getLookbackDays() {
        return lookbackDays;
    }

    public Double getMaxDaysLeft() {
        return maxDaysLeft;
    }

    public Double getMinGapPct() {
        return minGapPct;
    }
}