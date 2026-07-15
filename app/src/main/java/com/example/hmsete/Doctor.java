package com.example.hmsete;

public class Doctor {
    private String name;
    private String specialty;
    private String experience;
    private String phone;
    private int imageResId; // Ye variable image hold karega

    public Doctor(String name, String specialty, String experience, String phone, int imageResId) {
        this.name = name;
        this.specialty = specialty;
        this.experience = experience;
        this.phone = phone;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public String getExperience() { return experience; }
    public String getPhone() { return phone; }
    public int getImageResId() { return imageResId; }
}