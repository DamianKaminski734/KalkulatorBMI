package com.example.kalkulatorbmi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class activity_co_to_bmi extends AppCompatActivity {

    TextView bmiShow;
    TextView yourBMI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_co_to_bmi);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bmiShow = findViewById(R.id.bmiShow);
        yourBMI = findViewById(R.id.yourBMI);

        Intent intent = getIntent();

        float bmi = intent.getFloatExtra("BMI", 0);

        yourBMI.setText("Twoje BMI: " + bmi);

        String interpretation;

        if (bmi < 18.5f) {
            interpretation = "Niedowaga";
        } else if (bmi <= 25f) {
            interpretation = "Pożądana masa ciała";
        } else {
            interpretation = "Nadwaga";
        }

        bmiShow.setText(interpretation);
    }
}