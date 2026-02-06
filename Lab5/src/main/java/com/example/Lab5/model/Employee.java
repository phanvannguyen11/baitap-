package com.example.Lab5.model;


import java.util.List;

public class Employee {

    private String name;
    private String gender;
    private String department;
    private List<String> skills;

    // getter & setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}
