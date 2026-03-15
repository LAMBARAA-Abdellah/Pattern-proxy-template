package org.example.patterns.template;

/**
 * Abstract Class in the Template Method pattern.
 * Defines the skeleton of a data processing algorithm.
 */
public abstract class DataProcessor {
    /**
     * The Template Method.
     * Defines the structure of the algorithm.
     */
    public final void process() {
        readData();
        parseData();
        saveData();
    }

    protected abstract void readData();

    protected abstract void parseData();

    private void saveData() {
        System.out.println("Saving processed data to Database...");
    }
}
