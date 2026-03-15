package org.example.patterns;

import org.example.patterns.proxy.Image;
import org.example.patterns.proxy.ProxyImage;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.Assert.assertTrue;

public class ProxyPatternTest {
    @Test
    public void testProxyLazyLoading() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        Image image = new ProxyImage("test.jpg");
        assertTrue("Output should be empty before display", outContent.toString().isEmpty());

        image.display();
        String firstOutput = outContent.toString();
        assertTrue("First call should load from disk", firstOutput.contains("Loading test.jpg from disk"));
        assertTrue("First call should display", firstOutput.contains("Displaying test.jpg"));

        outContent.reset();
        image.display();
        String secondOutput = outContent.toString();
        assertTrue("Second call should NOT load from disk", !secondOutput.contains("Loading test.jpg from disk"));
        assertTrue("Second call should still display", secondOutput.contains("Displaying test.jpg"));
    }
}
