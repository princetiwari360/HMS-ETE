package com.example.hmsete;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hmsete.databinding.ActivityDashboardBinding;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private ActivityDashboardBinding binding;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ViewBinding initialize kar rahe hain
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        binding.cardPatients.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, PatientListActivity.class)));
        binding.cardMLPredict.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, MlPredictActivity.class)));
        binding.cardDoctors.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, DoctorListActivity.class)));
        binding.cardAppointments.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, AddAppointmentActivity.class)));
        binding.cardDepartments.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, DepartmentActivity.class)));
        binding.cardPharmacy.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, PharmacyActivity.class)));
        binding.cardBilling.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, BillingActivity.class)));

        // NAYA: BMI Calculator Click Listener
        // Note: activity_dashboard.xml me ek naya CardView banayein jiska ID 'cardBmi' ho
        binding.cardBmi.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, BmiCalculatorActivity.class)));

        // Logout Click Listener
        binding.cardLogout.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadChartData(); // Jab bhi user dashboard par wapas aaye, chart refresh ho
    }

    private void loadChartData() {
        int patients = databaseHelper.getPatientCount();
        int appointments = databaseHelper.getAppointmentCount();
        int medicines = databaseHelper.getMedicineCount();

        ArrayList<PieEntry> entries = new ArrayList<>();
        if(patients > 0) entries.add(new PieEntry(patients, "Patients"));
        if(appointments > 0) entries.add(new PieEntry(appointments, "Appointments"));
        if(medicines > 0) entries.add(new PieEntry(medicines, "Medicines"));

        // Agar DB empty hai, to dummy stat dikhayein
        if(entries.isEmpty()) {
            entries.add(new PieEntry(1, "No Data Yet"));
        }

        PieDataSet dataSet = new PieDataSet(entries, "System Stats");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(14f);

        PieData pieData = new PieData(dataSet);
        binding.pieChart.setData(pieData);
        binding.pieChart.getDescription().setEnabled(false);
        binding.pieChart.setCenterText("Live Overview");
        binding.pieChart.setCenterTextSize(16f);
        binding.pieChart.animateY(1000);
        binding.pieChart.invalidate();
    }
}