package com.komputerkit.konversisuhu;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerConversion;
    private EditText editTextNumberDecimal;
    private Button button;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinnerConversion = findViewById(R.id.spinner); // gunakan spinner utama untuk pilihan konversi
        editTextNumberDecimal = findViewById(R.id.editTextNumberDecimal);
        button = findViewById(R.id.button);
        textViewResult = findViewById(R.id.textView2);

        String[] conversions = {
                "Celsius ke Reamur",
                "Celsius ke Fahrenheit",
                "Celsius ke Kelvin",
                "Reamur ke Celsius",
                "Reamur ke Fahrenheit",
                "Reamur ke Kelvin",
                "Fahrenheit ke Celsius",
                "Fahrenheit ke Reamur",
                "Fahrenheit ke Kelvin",
                "Kelvin ke Celsius",
                "Kelvin ke Reamur",
                "Kelvin ke Fahrenheit"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, conversions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerConversion.setAdapter(adapter);

        button.setOnClickListener(v -> convertTemperature());
    }

    private void convertTemperature() {
        String input = editTextNumberDecimal.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(this, "Nilai Tidak Boleh Kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        double value;
        try {
            value = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show();
            return;
        }

        int pos = spinnerConversion.getSelectedItemPosition();
        double result = 0;

        switch (pos) {
            case 0: // Celsius ke Reamur
                result = CtoR(value);
                break;
            case 1: // Celsius ke Fahrenheit
                result = CtoF(value);
                break;
            case 2: // Celsius ke Kelvin
                result = CtoK(value);
                break;
            case 3: // Reamur ke Celsius
                result = RtoC(value);
                break;
            case 4: // Reamur ke Fahrenheit
                result = RtoF(value);
                break;
            case 5: // Reamur ke Kelvin
                result = RtoK(value);
                break;
            case 6: // Fahrenheit ke Celsius
                result = FtoC(value);
                break;
            case 7: // Fahrenheit ke Reamur
                result = FtoR(value);
                break;
            case 8: // Fahrenheit ke Kelvin
                result = FtoK(value);
                break;
            case 9: // Kelvin ke Celsius
                result = KtoC(value);
                break;
            case 10: // Kelvin ke Reamur
                result = KtoR(value);
                break;
            case 11: // Kelvin ke Fahrenheit
                result = KtoF(value);
                break;
        }

        textViewResult.setText(String.format("%.2f", result));
    }

    // Fungsi konversi
    private double CtoR(double c) {
        return c * 4.0 / 5.0;
    }

    private double CtoF(double c) {
        return c * 9.0 / 5.0 + 32.0;
    }

    private double CtoK(double c) {
        return c + 273.15;
    }

    private double RtoC(double r) {
        return r * 5.0 / 4.0;
    }

    private double RtoF(double r) {
        return r * 9.0 / 4.0 + 32.0;
    }

    private double RtoK(double r) {
        return r * 5.0 / 4.0 + 273.15;
    }

    private double FtoC(double f) {
        return (f - 32.0) * 5.0 / 9.0;
    }

    private double FtoR(double f) {
        return (f - 32.0) * 4.0 / 9.0;
    }

    private double FtoK(double f) {
        return (f - 32.0) * 5.0 / 9.0 + 273.15;
    }

    private double KtoC(double k) {
        return k - 273.15;
    }

    private double KtoR(double k) {
        return (k - 273.15) * 4.0 / 5.0;
    }

    private double KtoF(double k) {
        return (k - 273.15) * 9.0 / 5.0 + 32.0;
    }
}