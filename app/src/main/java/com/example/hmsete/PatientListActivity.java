package com.example.hmsete;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.SearchView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.hmsete.databinding.ActivityPatientListBinding;

public class PatientListActivity extends AppCompatActivity {

    private ActivityPatientListBinding binding;
    private DatabaseHelper databaseHelper;
    private PatientAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityPatientListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);
        binding.recyclerViewPatients.setLayoutManager(new LinearLayoutManager(this));

        loadAllPatients();

        binding.fabAddPatient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PatientListActivity.this, AddPatientActivity.class);
                startActivity(intent);
            }
        });

        // LIVE SEARCH LOGIC
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Jab bhi user type karega, DB me search hoga
                Cursor cursor = databaseHelper.searchPatients(newText);
                if (adapter != null) {
                    adapter.swapCursor(cursor);
                }
                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAllPatients();
    }

    private void loadAllPatients() {
        Cursor cursor = databaseHelper.getAllPatients();
        if(adapter == null) {
            adapter = new PatientAdapter(this, cursor);
            binding.recyclerViewPatients.setAdapter(adapter);
        } else {
            adapter.swapCursor(cursor);
        }
    }
}