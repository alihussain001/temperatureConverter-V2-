# Temperature Converter (Java Swing)

A simple desktop Temperature Converter built with Java Swing for an OOP university project.

## Features
- Converts between four units: Celsius, Fahrenheit, Kelvin, Rankine.
- All 12 directional conversions supported.
- Input validation (empty, non-numeric, physically impossible temperatures).
- Clear button to reset the form.

## Project Structure
```
src/converttemperature/
├── Main.java            // Entry point, creates the JFrame
├── Temperature.java     // Data + conversion logic (Encapsulation)
└── ConverterPanel.java  // GUI, extends JPanel (Inheritance)
```

## How to Run
1. Compile: `javac -d out src/converttemperature/*.java`
2. Run: `java -cp out converttemperature.Main`

Or open the project in Apache NetBeans and run `Main`.

## OOP Pillars Used

### 1. Encapsulation (in `Temperature`)
- `value` and `unit` are `private`.
- They are set through the constructor and read through `getValue()` / `getUnit()`.
- Outside classes cannot change them directly, which protects the data.

### 2. Inheritance (in `ConverterPanel`)
- `ConverterPanel extends JPanel`.
- `extends` means ConverterPanel inherits all features of Swing's JPanel (layout, painting, etc.) and adds its own GUI components.
- This avoids rewriting basic panel behavior.

No polymorphism or abstraction is used, keeping the project focused on the two required pillars.

## Conversion Approach
1. Convert the input value to Celsius (`toCelsius()`).
2. Convert that Celsius value to the target unit (`fromCelsius(...)`).
3. `convertTo(targetUnit)` combines both steps.

This avoids writing a separate formula for all 12 pairs.

## Possible Viva Questions and Answers

**Q: What is encapsulation?**
A: Hiding internal data (private fields) and exposing access through public methods. In `Temperature`, `value` and `unit` are private; only the constructor and getters touch them.

**Q: Why are the fields private?**
A: So other classes cannot change them directly, keeping the object's data consistent and controlled.

**Q: What is inheritance?**
A: A class acquiring properties/methods from another class. `ConverterPanel extends JPanel` inherits JPanel's behavior.

**Q: What does `extends` do?**
A: It makes ConverterPanel a subclass of JPanel, so it IS-A JPanel and can be added to a JFrame.

**Q: Why two conversion methods instead of 12?**
A: Converting everything through Celsius needs only 4 + 4 = 8 formulas instead of 12, and each method has one responsibility.

**Q: Why use `5.0 / 9.0` instead of `5 / 9`?**
A: `5 / 9` is integer division and gives 0. Using doubles keeps the decimal result.

**Q: How is invalid input handled?**
A: Empty input and non-numeric text are caught; physically impossible temperatures (below absolute zero) are rejected with JOptionPane messages.

**Q: Which method does the GUI call for conversion?**
A: `convertTo(String targetUnit)`, which internally calls `toCelsius()` then `fromCelsius(...)`.
