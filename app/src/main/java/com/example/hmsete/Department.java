package com.example.hmsete;

public class Department {
    private String name;
    private String headDoctor;
    private String bedCapacity;
    private String emergencyContact;

    public Department(String name, String headDoctor, String bedCapacity, String emergencyContact) {
        this.name = name;
        this.headDoctor = headDoctor;
        this.bedCapacity = bedCapacity;
        this.emergencyContact = emergencyContact;
    }

    public String getName() { return name; }
    public String getHeadDoctor() { return headDoctor; }
    public String getBedCapacity() { return bedCapacity; }
    public String getEmergencyContact() { return emergencyContact; }
}