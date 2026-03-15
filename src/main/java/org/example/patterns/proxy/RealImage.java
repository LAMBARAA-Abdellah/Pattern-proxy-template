package org.example.patterns.proxy;

/**
 * RealSubject class in the Proxy pattern.
 * Performs the expensive operation (loading from disk).
 */
public class RealImage implements Image {
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk(fileName);
    }

    /**
     * Simulates an expensive operation like loading an image from disk.
     */
    private void loadFromDisk(String fileName) {
        System.out.println("Loading " + fileName + " from disk... (Expensive Operation)");
    }

    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
    }
}
