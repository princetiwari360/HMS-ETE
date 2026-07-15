package com.example.hmsete;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;

import com.example.hmsete.databinding.ActivityDepartmentBinding;

public class DepartmentActivity extends AppCompatActivity {

    private ActivityDepartmentBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDepartmentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.recyclerViewDepartments.setLayoutManager(new LinearLayoutManager(this));

        // Adding Static Professional Data for Hospital Departments
        List<Department> deptList = new ArrayList<>();
        deptList.add(new Department("Cardiology (Heart)", "Dr. Sharma", "50 Beds", "Ext: 101"));
        deptList.add(new Department("Neurology (Brain)", "Dr. Gupta", "30 Beds", "Ext: 102"));
        deptList.add(new Department("Emergency & Trauma (ICU)", "Dr. Khan", "20 Beds", "Ext: 100"));
        deptList.add(new Department("Pediatrics (Children)", "Dr. Singh", "40 Beds", "Ext: 103"));
        deptList.add(new Department("Orthopedics (Bones)", "Dr. Iyer", "35 Beds", "Ext: 104"));
        deptList.add(new Department("General Ward", "Dr. Verma", "100 Beds", "Ext: 105"));

        DepartmentAdapter adapter = new DepartmentAdapter(deptList);
        binding.recyclerViewDepartments.setAdapter(adapter);
    }
}