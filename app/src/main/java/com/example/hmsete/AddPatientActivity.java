package com.example.hmsete;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hmsete.databinding.ActivityAddPatientBinding;

public class AddPatientActivity extends AppCompatActivity {

    private ActivityAddPatientBinding binding;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAddPatientBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        binding.btnSavePatient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                savePatientData();
            }
        });
    }

    private void savePatientData() {
        String name = binding.etPatientName.getText().toString().trim();
        String age = binding.etAge.getText().toString().trim();
        String phone = binding.etPhone.getText().toString().trim();
        String disease = binding.etDisease.getText().toString().trim();

        // Get selected gender
        int selectedId = binding.radioGroupGender.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedId);
        String gender = selectedRadioButton.getText().toString();

        // Validations
        if (name.isEmpty() || age.isEmpty() || phone.isEmpty() || disease.isEmpty()) {
            Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show();
            return;
        }

        // Insert into database
        boolean isInserted = databaseHelper.insertPatient(name, age, gender, phone, disease);

        if (isInserted) {
            Toast.makeText(this, "Patient Saved Successfully!", Toast.LENGTH_LONG).show();
            finish(); // Yeh screen band kar dega aur wapas Dashboard bhej dega
        } else {
            Toast.makeText(this, "Failed to save patient.", Toast.LENGTH_SHORT).show();
        }
    }
}