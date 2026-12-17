/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;



/**
 *
 * @author Ahmed abdelhafez
 */
public class Teacher extends Member {
    
    private final String department;

    public Teacher(int id, String name, String department) {
        super(id, name, "Teacher", 5);
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be blank.");
        }
        this.department = department.trim();
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
}
   
   
    
    
    
    

