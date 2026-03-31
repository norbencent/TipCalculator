package com.example.tipcalculatorv1;

import static android.os.Build.*;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText costOfServiceInput;
    private SeekBar tipSeekBar;
    private TextView tipAmountDisplay;
    private final TipCalculator calculator = new TipCalculator();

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

        costOfServiceInput = findViewById(R.id.costOfService);
        tipSeekBar         = findViewById(R.id.tip_seeker);
        tipAmountDisplay   = findViewById(R.id.tipAmount);

        tipSeekBar.setMax(10);
        if (VERSION.SDK_INT >= VERSION_CODES.O) {
            tipSeekBar.setMin(1);
        }
        tipSeekBar.setProgress(1);
    }

    public void calculateTip(View view) {

        String stringInTextField = costOfServiceInput.getText().toString().trim();

        if (stringInTextField.isEmpty()) {
            Toast.makeText(this, "Please enter the cost of service", Toast.LENGTH_SHORT).show();
            return;
        }

        double cost;

        try {
            cost = Double.parseDouble(stringInTextField);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
            return;
        }

        int percent = tipSeekBar.getProgress();
        double tip  = calculator.calculateTip(percent, cost);

        tipAmountDisplay.setText(
                String.format(Locale.getDefault(), "%.2f", tip)
        );
    }
}