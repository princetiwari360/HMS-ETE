package com.example.hmsete;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;

import com.example.hmsete.databinding.ActivityDoctorListBinding;

public class DoctorListActivity extends AppCompatActivity {

    private ActivityDoctorListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDoctorListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.recyclerViewDoctors.setLayoutManager(new LinearLayoutManager(this));

        List<Doctor> doctorList = new ArrayList<>();
        // Jab real images daalo, toh "android.R.drawable.ic_menu_camera" ko "R.drawable.your_image_name" se replace kar dena
        doctorList.add(new Doctor("Dr. Prince (PhD)", "Cardiologist", "15 Years", "+91 6203811578", android.R.drawable.ic_menu_camera));
        doctorList.add(new Doctor("Dr. Aniket", "Neurologist", "12 Years", "+91 9876500002", android.R.drawable.ic_menu_camera));
        doctorList.add(new Doctor("Dr. Vaibhav", "Endocrinologist", "8 Years", "+91 9876500003", android.R.drawable.ic_menu_camera));
        doctorList.add(new Doctor("Dr. Akhilesh", "Orthopedic", "20 Years", "+91 9876500004", android.R.drawable.ic_menu_camera));
        doctorList.add(new Doctor("Dr. Rajeev Kumar", "General Physician", "5 Years", "+91 9876500005", android.R.drawable.ic_menu_camera));

        DoctorAdapter adapter = new DoctorAdapter(doctorList);
        binding.recyclerViewDoctors.setAdapter(adapter);
    }
}