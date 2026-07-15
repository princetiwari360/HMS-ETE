package com.example.hmsete;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hmsete.databinding.ActivityAddMedicineBinding;

public class AddMedicineActivity extends AppCompatActivity {

    private ActivityAddMedicineBinding binding;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAddMedicineBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        binding.btnSaveMedicine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveMedicineData();
            }
        });
    }

    private void saveMedicineData() {
        String name = binding.etMedName.getText().toString().trim();
        String category = binding.etMedCategory.getText().toString().trim();
        String stockStr = binding.etMedStock.getText().toString().trim();
        String priceStr = binding.etMedPrice.getText().toString().trim();

        if (name.isEmpty() || category.isEmpty() || stockStr.isEmpty() || priceStr.isEmpty()) {
            Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int stock = Integer.parseInt(stockStr);
            double price = Double.parseDouble(priceStr);

            boolean isInserted = databaseHelper.insertMedicine(name, category, stock, price);
            if (isInserted) {
                Toast.makeText(this, "Medicine Added to Inventory!", Toast.LENGTH_LONG).show();
                finish(); // Go back to Pharmacy list
            } else {
                Toast.makeText(this, "Failed to save medicine.", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid Number format", Toast.LENGTH_SHORT).show();
        }
    }
}