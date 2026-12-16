
package com;

import com.DTOCLASS.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InputReaderTest {

    @TempDir
    Path dir;

    private Path createFile(String name, String content)
            throws Exception {
        Path file = dir.resolve(name);
        Files.writeString(file, content);
        return file;
    }

    @Test
    void testCsvReader() throws Exception {

        Path file = createFile("usage.csv", """
            date,host,used_gb,total_gb,inode_pct
            2026-09-01,db-prod-01,740,1000,62.0
            """);

        List<DiskSnapshot> records =
            CsvReader.read(file.toString());

        assertEquals(1, records.size());
        assertEquals("db-prod-01", records.get(0).getHost());
        assertEquals(740.0, records.get(0).getUsedGb());
    }

    @Test
    void testInvalidCsv() throws Exception {

        Path file = createFile("invalid.csv", """
            date,host,used_gb,total_gb,inode_pct
            2026-09-01,db-prod-01,740,1000,
            """);

        assertThrows(IllegalArgumentException.class,
            () -> CsvReader.read(file.toString()));
    }

    @Test
    void testRulesReader() throws Exception {

        Path file = createFile("rules.json", """
            [
              {
                "id":"1",
                "host":"db-prod-01",
                "type":"utilization_pct",
                "threshold_pct":85,
                "hysteresis_pct":3
              }
            ]
            """);

        List<Rule> rules =
            RulesReader.read(file.toString());

        assertEquals(1, rules.size());
        assertEquals("1", rules.get(0).getId());
        assertEquals("db-prod-01", rules.get(0).getHost());
        assertEquals(85.0, rules.get(0).getThresholdPct(), 0.0001);
    }
}
