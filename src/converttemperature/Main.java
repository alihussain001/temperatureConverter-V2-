package converttemperature;

import javax.swing.*;

/**
 * Main class of the Temperature Converter application.
 * It contains the main method, which is the entry point of the program.
 * Its only job is to create the main window (JFrame) and show it.
 */
public class Main {

    /**
     * The main method runs automatically when the program starts.
     * It creates the JFrame, puts the ConverterPanel inside it,
     * and makes the window visible on the screen.
     *
     * @param args command-line arguments (not used here)
     */
    public static void main(String[] args) {
        // Create the main application window with a title
        JFrame frame = new JFrame("Temperature Converter");

        // Make the program exit when the user closes the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the window size: width = 360, height = 260
        frame.setSize(360, 260);

        // Center the window on the screen
        frame.setLocationRelativeTo(null);

        // Create our custom panel (the GUI) and add it to the frame
        ConverterPanel panel = new ConverterPanel();
        frame.add(panel);

        // Make the window visible to the user
        frame.setVisible(true);
    }
}
