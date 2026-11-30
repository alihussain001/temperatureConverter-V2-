package converttemperature;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * ConverterPanel class.
 *
 * This class builds the graphical user interface (GUI) of the application.
 * It extends JPanel, which demonstrates the second OOP pillar: INHERITANCE.
 * - "extends JPanel" means ConverterPanel inherits all features of Swing's JPanel.
 * - We then add our own components (labels, text field, dropdowns, buttons).
 */
public class ConverterPanel extends JPanel {

    // GUI components used in this panel
    private JTextField inputField;      // where the user types the temperature
    private JComboBox<String> fromBox;  // dropdown for the source unit
    private JComboBox<String> toBox;    // dropdown for the target unit
    private JButton convertButton;      // button to perform the conversion
    private JButton clearButton;        // button to clear the form
    private JLabel resultLabel;         // label to show the result

    /**
     * Constructor: builds the GUI layout and sets up button actions.
     */
    public ConverterPanel() {
        // Use a simple BorderLayout: NORTH (top), CENTER (middle), SOUTH (bottom)
        setLayout(new BorderLayout(10, 10));

        // ---- Top: application heading ----
        JLabel heading = new JLabel("Temperature Converter", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        add(heading, BorderLayout.NORTH);

        // The four temperature units supported by this application
        String[] units = {"Celsius", "Fahrenheit", "Kelvin", "Rankine"};

        // ---- Middle: form with input, dropdowns, and buttons ----
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));

        form.add(new JLabel("Temperature:"));
        inputField = new JTextField(10);
        form.add(inputField);

        form.add(new JLabel("From:"));
        fromBox = new JComboBox<>(units);
        form.add(fromBox);

        form.add(new JLabel("To:"));
        toBox = new JComboBox<>(units);
        form.add(toBox);

        convertButton = new JButton("Convert");
        clearButton = new JButton("Clear");
        form.add(convertButton);
        form.add(clearButton);

        add(form, BorderLayout.CENTER);

        // ---- Bottom: result display ----
        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(resultLabel, BorderLayout.SOUTH);

        // ---- Convert button action ----
        // When the user clicks "Convert", read input, validate, convert, and show result.
        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Read the text typed by the user and remove extra spaces
                String text = inputField.getText().trim();

                // 1. Check for empty input
                if (text.isEmpty()) {
                    JOptionPane.showMessageDialog(ConverterPanel.this,
                            "Please enter a temperature value.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return; // stop here, do not convert
                }

                // 2. Try to convert the text into a number
                double inputValue;
                try {
                    inputValue = Double.parseDouble(text);
                } catch (NumberFormatException ex) {
                    // Text is not a valid number
                    JOptionPane.showMessageDialog(ConverterPanel.this,
                            "Please enter a valid number.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return; // stop here, do not convert
                }

                // Get the selected source and target units from the dropdowns
                String fromUnit = (String) fromBox.getSelectedItem();
                String toUnit = (String) toBox.getSelectedItem();

                // 3. Validate physically impossible temperatures (below absolute zero)
                if (fromUnit.equals("Celsius") && inputValue < -273.15) {
                    JOptionPane.showMessageDialog(ConverterPanel.this,
                            "Celsius cannot be below -273.15.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (fromUnit.equals("Fahrenheit") && inputValue < -459.67) {
                    JOptionPane.showMessageDialog(ConverterPanel.this,
                            "Fahrenheit cannot be below -459.67.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (fromUnit.equals("Kelvin") && inputValue < 0) {
                    JOptionPane.showMessageDialog(ConverterPanel.this,
                            "Kelvin cannot be negative.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (fromUnit.equals("Rankine") && inputValue < 0) {
                    JOptionPane.showMessageDialog(ConverterPanel.this,
                            "Rankine cannot be negative.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 4. Create a Temperature object and perform the conversion
                Temperature temp = new Temperature(inputValue, fromUnit);
                double result = temp.convertTo(toUnit);

                // 5. Display the result rounded to two decimal places
                resultLabel.setText(String.format("Result: %.2f %s", result, toUnit));
            }
        });

        // ---- Clear button action ----
        // When the user clicks "Clear", reset the input, result, and dropdowns.
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inputField.setText("");          // clear the input field
                resultLabel.setText("Result: ");  // reset the result label
                fromBox.setSelectedIndex(0);     // reset "From" dropdown
                toBox.setSelectedIndex(0);       // reset "To" dropdown
            }
        });
    }
}
