package com.example.hmsete;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.hmsete.databinding.ActivityPharmacyBinding;

public class PharmacyActivity extends AppCompatActivity {

    private ActivityPharmacyBinding binding;
    private DatabaseHelper databaseHelper;
    private MedicineAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityPharmacyBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        binding.recyclerViewMedicines.setLayoutManager(new LinearLayoutManager(this));

        loadMedicines();

        // CHANGED: Now opens the form instead of dummy data
        binding.fabAddMedicine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PharmacyActivity.this, AddMedicineActivity.class);
                startActivity(intent);
            }
        });
    }

    // Refresh list when coming back from Add Medicine form
    @Override
    protected void onResume() {
        super.onResume();
        loadMedicines();
    }

    private void loadMedicines() {
        Cursor cursor = databaseHelper.getAllMedicines();
        if (adapter == null) {
            adapter = new MedicineAdapter(this, cursor);
            binding.recyclerViewMedicines.setAdapter(adapter);
        } else {
            adapter.swapCursor(cursor);
        }
    }
}