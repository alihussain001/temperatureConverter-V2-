package converttemperature;

/**
 * Temperature class.
 *
 * This class stores a temperature value and its unit.
 * It also contains all the conversion logic.
 *
 * OOP pillar demonstrated here: ENCAPSULATION.
 * - The fields (value, unit) are private.
 * - They can only be set through the constructor.
 * - They can only be read through getter methods.
 */
public class Temperature {

    // ENCAPSULATION: private fields cannot be accessed directly from other classes.
    // This protects the data from being changed in unexpected ways.
    private double value;   // the numeric temperature value
    private String unit;    // the unit: "Celsius", "Fahrenheit", "Kelvin", or "Rankine"

    /**
     * Constructor: creates a new Temperature object.
     * It receives a value and a unit and stores them in the private fields.
     *
     * @param value the numeric temperature value
     * @param unit  the temperature unit
     */
    public Temperature(double value, String unit) {
        // "this" refers to the current object's field
        this.value = value;
        this.unit = unit;
    }

    /**
     * Getter method: returns the stored temperature value.
     *
     * @return the temperature value
     */
    public double getValue() {
        return value;
    }

    /**
     * Getter method: returns the stored temperature unit.
     *
     * @return the temperature unit
     */
    public String getUnit() {
        return unit;
    }

    /**
     * Converts the stored temperature into Celsius.
     * Uses a switch statement to pick the correct formula for the source unit.
     *
     * @return the temperature converted to Celsius
     */
    public double toCelsius() {
        double celsius; // will hold the result in Celsius

        // Choose the formula based on the source unit
        switch (unit) {
            case "Celsius":
                // Already Celsius, no conversion needed
                celsius = value;
                break;
            case "Fahrenheit":
                // Fahrenheit to Celsius formula
                celsius = (value - 32) * 5.0 / 9.0;
                break;
            case "Kelvin":
                // Kelvin to Celsius formula
                celsius = value - 273.15;
                break;
            case "Rankine":
                // Rankine to Celsius formula
                celsius = (value - 491.67) * 5.0 / 9.0;
                break;
            default:
                // Unknown unit: keep the value as it is
                celsius = value;
                break;
        }

        return celsius;
    }

    /**
     * Converts a Celsius value into the selected target unit.
     * Uses a switch statement to pick the correct formula for the target unit.
     *
     * @param celsius     the temperature in Celsius
     * @param targetUnit  the unit to convert to
     * @return the temperature converted to the target unit
     */
    public double fromCelsius(double celsius, String targetUnit) {
        double result; // will hold the final result

        // Choose the formula based on the target unit
        switch (targetUnit) {
            case "Celsius":
                // Already Celsius, no conversion needed
                result = celsius;
                break;
            case "Fahrenheit":
                // Celsius to Fahrenheit formula
                result = celsius * 9.0 / 5.0 + 32;
                break;
            case "Kelvin":
                // Celsius to Kelvin formula
                result = celsius + 273.15;
                break;
            case "Rankine":
                // Celsius to Rankine formula
                result = celsius * 9.0 / 5.0 + 491.67;
                break;
            default:
                // Unknown unit: keep the value as it is
                result = celsius;
                break;
        }

        return result;
    }

    /**
     * Full conversion: source unit -> Celsius -> target unit.
     * This is the method the GUI calls to get the final converted value.
     *
     * @param targetUnit the unit to convert to
     * @return the final converted temperature value
     */
    public double convertTo(String targetUnit) {
        // Step 1: convert the input value to Celsius
        double celsius = toCelsius();
        // Step 2: convert that Celsius value to the target unit
        return fromCelsius(celsius, targetUnit);
    }
}
