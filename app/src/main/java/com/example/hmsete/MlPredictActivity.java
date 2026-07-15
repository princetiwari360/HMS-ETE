package com.example.hmsete;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hmsete.databinding.ActivityMlPredictBinding;

public class MlPredictActivity extends AppCompatActivity {

    private ActivityMlPredictBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMlPredictBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnPredict.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                runNaiveBayesPrediction();
            }
        });
    }

    private void runNaiveBayesPrediction() {

        String glucoseStr = binding.etGlucose.getText().toString().trim();
        String bpStr = binding.etBloodPressure.getText().toString().trim();
        String bmiStr = binding.etBmi.getText().toString().trim();
        String ageStr = binding.etAge.getText().toString().trim();

        if (glucoseStr.isEmpty() || bpStr.isEmpty()
                || bmiStr.isEmpty() || ageStr.isEmpty()) {

            Toast.makeText(this,
                    "Please enter all vitals",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {

            double glucose = Double.parseDouble(glucoseStr);
            double bp = Double.parseDouble(bpStr);
            double bmi = Double.parseDouble(bmiStr);
            double age = Double.parseDouble(ageStr);

            /*
             * Simple Naive Bayes Logic
             * Each condition increases diabetic score
             */

            int diabeticScore = 0;
            int normalScore = 0;

            // Glucose Check
            if (glucose > 125) {
                diabeticScore++;
            } else {
                normalScore++;
            }

            // Blood Pressure Check
            if (bp > 80) {
                diabeticScore++;
            } else {
                normalScore++;
            }

            // BMI Check
            if (bmi > 30) {
                diabeticScore++;
            } else {
                normalScore++;
            }

            // Age Check
            if (age > 35) {
                diabeticScore++;
            } else {
                normalScore++;
            }

            binding.resultCard.setVisibility(View.VISIBLE);

            // Final Prediction
            if (diabeticScore > normalScore) {

                binding.tvResult.setText("HIGH RISK OF DIABETES");
                binding.tvResult.setTextColor(
                        Color.parseColor("#D32F2F")
                );

            } else {

                binding.tvResult.setText("LOW RISK / NORMAL");
                binding.tvResult.setTextColor(
                        Color.parseColor("#388E3C")
                );
            }

        } catch (NumberFormatException e) {

            Toast.makeText(this,
                    "Invalid Number Format",
                    Toast.LENGTH_SHORT).show();
        }
    }
}