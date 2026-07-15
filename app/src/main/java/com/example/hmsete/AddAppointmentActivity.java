package com.example.hmsete;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hmsete.databinding.ActivityAddAppointmentBinding;

import java.util.Calendar;

public class AddAppointmentActivity extends AppCompatActivity {

    private ActivityAddAppointmentBinding binding;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAddAppointmentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        // Date Picker Logic
        binding.etAppDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        // Time Picker Logic
        binding.etAppTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTimePicker();
            }
        });

        // Save Button Logic
        binding.btnBookAppointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bookAppointment();
            }
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                        binding.etAppDate.setText(selectedDate);
                    }
                }, year, month, day);
        datePickerDialog.show();
    }

    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        String amPm = (hourOfDay >= 12) ? "PM" : "AM";
                        int formattedHour = (hourOfDay == 0 || hourOfDay == 12) ? 12 : hourOfDay % 12;
                        String timeString = String.format("%02d:%02d %s", formattedHour, minute, amPm);
                        binding.etAppTime.setText(timeString);
                    }
                }, hour, minute, false);
        timePickerDialog.show();
    }

    private void bookAppointment() {
        String patient = binding.etAppPatientName.getText().toString().trim();
        String doctor = binding.etAppDoctorName.getText().toString().trim();
        String date = binding.etAppDate.getText().toString().trim();
        String time = binding.etAppTime.getText().toString().trim();

        if (patient.isEmpty() || doctor.isEmpty() || date.isEmpty() || time.isEmpty()) {
            Toast.makeText(this, "Please fill all details!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isInserted = databaseHelper.insertAppointment(patient, doctor, date, time);
        if (isInserted) {
            Toast.makeText(this, "Appointment Booked Successfully!", Toast.LENGTH_LONG).show();
            finish(); // Wapas Dashboard pe jayega
        } else {
            Toast.makeText(this, "Booking Failed. Try again.", Toast.LENGTH_SHORT).show();
        }
    }
}