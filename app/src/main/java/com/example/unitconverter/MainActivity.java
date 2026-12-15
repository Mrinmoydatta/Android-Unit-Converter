
package com.example.unitconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    Spinner categorySpinner, fromSpinner, toSpinner;

    EditText inputValue;

    Button convertButton;

    TextView resultText;

    String[] categories = {
            "Length",
            "Weight",
            "Temperature"
    };

    String[] lengthUnits = {
            "Metre",
            "Kilometre",
            "Centimetre",
            "Millimetre",
            "Inch",
            "Foot",
            "Mile"
    };

    String[] weightUnits = {
            "Kilogram",
            "Gram",
            "Milligram",
            "Pound",
            "Ounce"
    };

    String[] temperatureUnits = {
            "Celsius",
            "Fahrenheit",
            "Kelvin"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect XML components with Java

        categorySpinner = findViewById(R.id.categorySpinner);

        fromSpinner = findViewById(R.id.fromSpinner);

        toSpinner = findViewById(R.id.toSpinner);

        inputValue = findViewById(R.id.inputValue);

        convertButton = findViewById(R.id.convertButton);

        resultText = findViewById(R.id.resultText);

        // Set category dropdown

        ArrayAdapter<String> categoryAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        categories
                );

        categoryAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        categorySpinner.setAdapter(categoryAdapter);

        // Listen for category changes

        categorySpinner.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        updateUnitSpinners(position);

                        resultText.setText(
                                "Your result will appear here"
                        );
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                }
        );

        // Convert button click

        convertButton.setOnClickListener(v -> convertUnits());

    }

    // Update source and target dropdowns

    private void updateUnitSpinners(int category) {

        String[] selectedUnits;

        if (category == 0) {

            selectedUnits = lengthUnits;

        } else if (category == 1) {

            selectedUnits = weightUnits;

        } else {

            selectedUnits = temperatureUnits;

        }

        ArrayAdapter<String> unitAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        selectedUnits
                );

        unitAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        fromSpinner.setAdapter(unitAdapter);

        toSpinner.setAdapter(
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        selectedUnits
                )
        );

        // Select default source and target units

        fromSpinner.setSelection(0);

        if (selectedUnits.length > 1) {
            toSpinner.setSelection(1);
        }

    }

    // Main conversion method

    private void convertUnits() {

        String input = inputValue.getText().toString().trim();

        // Validate empty input

        if (input.isEmpty()) {

            Toast.makeText(
                    this,
                    "Please enter a value",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        double value;

        // Validate numeric input

        try {

            value = Double.parseDouble(input);

            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            Toast.makeText(
                    this,
                    "Please enter a valid number",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int category = categorySpinner.getSelectedItemPosition();

        String fromUnit =
                fromSpinner.getSelectedItem().toString();

        String toUnit =
                toSpinner.getSelectedItem().toString();

        double result;

        // Select conversion category

        try {

            if (category == 0) {

                result = convertLength(value, fromUnit, toUnit);

            } else if (category == 1) {

                result = convertWeight(value, fromUnit, toUnit);

            } else {

                result = convertTemperature(value, fromUnit, toUnit);

            }

        } catch (IllegalArgumentException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // Display formatted result

        resultText.setText(
                String.format(
                        Locale.getDefault(),
                        "%s %s = %s %s",
                        formatNumber(value),
                        fromUnit,
                        formatNumber(result),
                        toUnit
                )
        );

    }

    // LENGTH CONVERSION

    private double convertLength(
            double value,
            String from,
            String to) {

        double meters = 0;

        switch (from) {

            case "Metre":
                meters = value;
                break;

            case "Kilometre":
                meters = value * 1000;
                break;

            case "Centimetre":
                meters = value * 0.01;
                break;

            case "Millimetre":
                meters = value * 0.001;
                break;

            case "Inch":
                meters = value * 0.0254;
                break;

            case "Foot":
                meters = value * 0.3048;
                break;

            case "Mile":
                meters = value * 1609.344;
                break;
        }

        switch (to) {

            case "Metre":
                return meters;

            case "Kilometre":
                return meters / 1000;

            case "Centimetre":
                return meters / 0.01;

            case "Millimetre":
                return meters / 0.001;

            case "Inch":
                return meters / 0.0254;

            case "Foot":
                return meters / 0.3048;

            case "Mile":
                return meters / 1609.344;
        }

        return value;
    }

    // WEIGHT CONVERSION

    private double convertWeight(
            double value,
            String from,
            String to) {

        double kilograms = 0;

        switch (from) {

            case "Kilogram":
                kilograms = value;
                break;

            case "Gram":
                kilograms = value * 0.001;
                break;

            case "Milligram":
                kilograms = value * 0.000001;
                break;

            case "Pound":
                kilograms = value * 0.45359237;
                break;

            case "Ounce":
                kilograms = value * 0.028349523125;
                break;
        }

        switch (to) {

            case "Kilogram":
                return kilograms;

            case "Gram":
                return kilograms * 1000;

            case "Milligram":
                return kilograms * 1000000;

            case "Pound":
                return kilograms / 0.45359237;

            case "Ounce":
                return kilograms / 0.028349523125;
        }

        return value;
    }

    // TEMPERATURE CONVERSION

    private double convertTemperature(
            double value,
            String from,
            String to) {

        double celsius;

        // Convert source to Celsius

        switch (from) {

            case "Celsius":
                celsius = value;
                break;

            case "Fahrenheit":
                celsius = (value - 32) * 5 / 9;
                break;

            case "Kelvin":
                celsius = value - 273.15;
                break;

            default:
                return value;
        }

        // Reject temperatures below absolute zero

        if (celsius < -273.15) {
            throw new IllegalArgumentException(
                    "Temperature cannot be below absolute zero"
            );
        }

        // Convert Celsius to target

        switch (to) {

            case "Celsius":
                return celsius;

            case "Fahrenheit":
                return (celsius * 9 / 5) + 32;

            case "Kelvin":
                return celsius + 273.15;
        }

        return value;
    }

    // Format numbers without unnecessary trailing zeros

    private String formatNumber(double number) {

        return String.format(
                        Locale.US,
                        "%.6f",
                        number
                ).replaceAll("0+$", "")
                .replaceAll("\\.$", "");
    }

}
