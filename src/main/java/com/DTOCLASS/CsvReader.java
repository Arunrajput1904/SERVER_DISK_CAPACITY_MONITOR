package com.DTOCLASS;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class CsvReader {

    public static List<DiskSnapshot> read(String file)
            throws IOException {

        List<DiskSnapshot> list = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(file))) {

            br.readLine();

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                DiskSnapshot snapshot = new DiskSnapshot(
                    LocalDate.parse(data[0].trim()),
                    data[1].trim(),
                    Double.parseDouble(data[2].trim()),
                    Double.parseDouble(data[3].trim()),
                    Double.parseDouble(data[4].trim())
                );

                list.add(snapshot);
            }
        }

        return list;
    }
}