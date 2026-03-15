package org.example.patterns;

import org.example.patterns.template.CSVDataProcessor;
import org.example.patterns.template.DataProcessor;
import org.example.patterns.template.JSONDataProcessor;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.Assert.assertTrue;

public class TemplateMethodPatternTest {
    @Test
    public void testCSVProcessor() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        DataProcessor processor = new CSVDataProcessor();
        processor.process();

        String output = outContent.toString();
        assertTrue(output.contains("Reading data from CSV file"));
        assertTrue(output.contains("Parsing CSV data structure"));
        assertTrue(output.contains("Saving processed data to Database"));
    }

    @Test
    public void testJSONProcessor() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        DataProcessor processor = new JSONDataProcessor();
        processor.process();

        String output = outContent.toString();
        assertTrue(output.contains("Reading data from JSON file"));
        assertTrue(output.contains("Parsing JSON data structure"));
        assertTrue(output.contains("Saving processed data to Database"));
    }
}
