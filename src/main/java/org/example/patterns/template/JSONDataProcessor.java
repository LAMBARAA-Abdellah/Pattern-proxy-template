package org.example.patterns.template;

/**
 * Concrete implementation for processing JSON data.
 */
public class JSONDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading data from JSON file...");
    }

    @Override
    protected void parseData() {
        System.out.println("Parsing JSON data structure...");
    }
}
