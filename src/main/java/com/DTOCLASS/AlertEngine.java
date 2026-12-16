package com.DTOCLASS;

import java.util.*;
import java.time.temporal.ChronoUnit;
import java.math.BigDecimal;

import com.DTOCLASS.*;

public class AlertEngine {

    public List<Alert> evaluate(
            Map<String, List<DiskSnapshot>> map,
            List<Rule> rules) {

        List<Alert> alerts = new ArrayList<>();

        for (Rule rule : rules) {

            List<DiskSnapshot> records =
                map.get(rule.getHost());

            if (records == null) continue;

            switch (rule.getType()) {

                case "utilization_pct":
                    utilization(rule, records, alerts);
                    break;

                case "daily_growth_gb":
                    dailyGrowth(rule, records, alerts);
                    break;

                case "days_to_full":
                    daysToFull(rule, records, alerts);
                    break;

                case "inode_divergence":
                    inodeDivergence(rule, records, alerts);
                    break;
            }
        }

        alerts.sort((a, b) -> {
            int result = a.getDate().compareTo(b.getDate());

            if (result != 0) return result;

            return a.getRuleId().compareTo(b.getRuleId());
        });

        return alerts;
    }


    private void utilization(
            Rule rule,
            List<DiskSnapshot> records,
            List<Alert> alerts) {

        boolean active = false;

        for (DiskSnapshot s : records) {

            double used =
                s.getUsedGb() / s.getTotalGb() * 100;

            double threshold = rule.getThresholdPct();

            if (!active && used >= threshold) {

                alerts.add(new Alert(
                    s.getDate(), rule.getId(), s.getHost(),
                    "utilization_pct >= " + fmt(threshold) + "%"
                ));

                active = true;
            }

            else if (active &&
                     used < threshold - rule.getHysteresisPct()) {

                active = false;
            }
        }
    }

    private void dailyGrowth(
            Rule rule,
            List<DiskSnapshot> records,
            List<Alert> alerts) {

        int streak = 0;
        int required = rule.getStreakDays();

        for (int i = 1; i < records.size(); i++) {

            DiskSnapshot prev = records.get(i - 1);
            DiskSnapshot curr = records.get(i);

            boolean consecutiveDay =
                    ChronoUnit.DAYS.between(
                            prev.getDate(), curr.getDate()
                    ) == 1;

            double growth =
                    curr.getUsedGb() - prev.getUsedGb();

            if (consecutiveDay &&
                    growth >= rule.getMinDeltaGb()) {

                streak++;

                if (streak == required) {

                    alerts.add(new Alert(
                            curr.getDate(), rule.getId(), curr.getHost(),
                            "daily_growth_gb >= " +
                                    fmt(rule.getMinDeltaGb()) +
                                    "GB (" + required + "d)"
                    ));
                }

            } else {
                streak = 0;
            }
        }
    }

    private void daysToFull(
            Rule rule,
            List<DiskSnapshot> records,
            List<Alert> alerts) {


        int lookback = rule.getLookbackDays();
        boolean active = false;

        for (int i = lookback; i < records.size(); i++) {

            double totalGrowth = 0;
            long totalDays = 0;

            for (int j = i - lookback + 1; j <= i; j++) {

                DiskSnapshot prev = records.get(j - 1);
                DiskSnapshot curr = records.get(j);

                long days = ChronoUnit.DAYS.between(
                    prev.getDate(), curr.getDate()
                );

                totalGrowth += curr.getUsedGb() - prev.getUsedGb();

                totalDays += days;

            }

            if (totalDays <= 0) {
                active = false;
                continue;
            }

            double avgGrowth = totalGrowth / totalDays;

            double remaining =
                records.get(i).getTotalGb() -
                records.get(i).getUsedGb();
            double daysLeft =
                avgGrowth > 0 ? remaining / avgGrowth :
                Double.POSITIVE_INFINITY;

            boolean triggered =
                avgGrowth > 0 &&
                daysLeft <= rule.getMaxDaysLeft();

            if (triggered && !active) {

                alerts.add(new Alert(
                    records.get(i).getDate(),
                    rule.getId(),
                    records.get(i).getHost(),
                    "days_to_full <= " +
                    fmt(rule.getMaxDaysLeft()) +
                    "d (" + fmt(daysLeft) + "d)"
                ));
            }
            active = triggered;
        }
    }

    private void inodeDivergence(
            Rule rule,
            List<DiskSnapshot> records,
            List<Alert> alerts) {

        for (int i = 1; i < records.size(); i++) {

            DiskSnapshot prev = records.get(i - 1);
            DiskSnapshot curr = records.get(i);

            if (ChronoUnit.DAYS.between(
                    prev.getDate(), curr.getDate()) != 1) {
                continue;
            }

            double previousGap =
                prev.getInodePct() -
                (prev.getUsedGb() / prev.getTotalGb() * 100);

            double currentGap =
                curr.getInodePct() -
                (curr.getUsedGb() / curr.getTotalGb() * 100);

            if (previousGap < rule.getMinGapPct() &&
                currentGap >= rule.getMinGapPct()) {

                alerts.add(new Alert(
                    curr.getDate(),
                    rule.getId(),
                    curr.getHost(),
                    "inode_divergence >= " +
                    fmt(rule.getMinGapPct()) + "%"
                ));
            }
        }
    }

    private String fmt(double value) {
        return BigDecimal.valueOf(value)
            .stripTrailingZeros()
            .toPlainString();
    }
}
