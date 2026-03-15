package org.example.patterns;

import org.example.patterns.proxy.Image;
import org.example.patterns.proxy.ProxyImage;
import org.example.patterns.template.CSVDataProcessor;
import org.example.patterns.template.DataProcessor;
import org.example.patterns.template.JSONDataProcessor;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Proxy Pattern Demonstration ===");
        Image image = new ProxyImage("test_image_10mb.jpg");

        // Image will be loaded from disk ONLY on the first display call
        System.out.println("First display call:");
        image.display();
        System.out.println("\nSecond display call (should be fast):");
        image.display();

        System.out.println("\n\n=== Template Method Pattern Demonstration ===");
        System.out.println("Processing CSV Data:");
        DataProcessor csvProcessor = new CSVDataProcessor();
        csvProcessor.process();

        System.out.println("\nProcessing JSON Data:");
        DataProcessor jsonProcessor = new JSONDataProcessor();
        jsonProcessor.process();
    }
}
