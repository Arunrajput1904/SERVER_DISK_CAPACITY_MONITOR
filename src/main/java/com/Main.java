package com;

import com.DTOCLASS.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println(
                    "Usage: java Main <csv-file> <json-file>"
            );
            return;
        }

        try {


            List<DiskSnapshot> records =
                    CsvReader.read(args[0]);

            List<Rule> rules =
                    RulesReader.read(args[1]);


            records.sort((a, b) -> {

                int result =
                        a.getHost().compareTo(b.getHost());

                if (result != 0) {
                    return result;
                }

                return a.getDate().compareTo(b.getDate());
            });

            // STEP 4: Group records by host
            Map<String, List<DiskSnapshot>> map =
                    new LinkedHashMap<>();

            for (DiskSnapshot snapshot : records) {

                String host = snapshot.getHost();

                if (!map.containsKey(host)) {
                    map.put(host, new ArrayList<>());
                }

                map.get(host).add(snapshot);
            }


            System.out.println(
                    "Snapshots loaded: " + records.size()
            );

            System.out.println(
                    "Rules loaded: " + rules.size()
            );

            for (Rule rule : rules) {
                System.out.println(
                        "Rule ID: " + rule.getId()
                                + " | Host: " + rule.getHost()
                                + " | Type: " + rule.getType()
                );
            }

            System.out.println("\nGrouped server records:");

            for (Map.Entry<String, List<DiskSnapshot>> entry
                    : map.entrySet()) {

                System.out.println("\nHost: " + entry.getKey());

                for (DiskSnapshot snapshot : entry.getValue()) {
                    System.out.println(snapshot);
                }
            }




            AlertEngine engine = new AlertEngine();

            List<Alert> alerts = engine.evaluate(map, rules);

// Print only fired alerts
            for (Alert alert : alerts) {
                System.out.println(alert);
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}