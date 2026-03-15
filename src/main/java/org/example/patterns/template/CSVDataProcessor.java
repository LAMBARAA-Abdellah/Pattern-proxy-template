package org.example.patterns.template;

/**
 * Concrete implementation for processing CSV data.
 */
public class CSVDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading data from CSV file...");
    }

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV data structure...");
    }
}
