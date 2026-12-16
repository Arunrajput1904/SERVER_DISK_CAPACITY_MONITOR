package com.DTOCLASS;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.lang.reflect.Type;

public class RulesReader {

    public static List<Rule> read(String file)
            throws IOException {

        try (Reader reader =
                 Files.newBufferedReader(Path.of(file))) {

            Gson gson = new Gson();

            Type ruleType =
                new TypeToken<List<Rule>>() {}.getType();

            List<Rule> rules =
                gson.fromJson(reader, ruleType);

            if (rules == null) {
                throw new IllegalArgumentException(
                    "Invalid or empty JSON rules file"
                );
            }

            return rules;
        }
    }
}