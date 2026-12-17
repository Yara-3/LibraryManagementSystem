/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;



/**
 *
 * @author Ahmed abdelhafez
 */
public class Student extends Member {
    
    private int grade;
    public Student(int id, String name, int borrowingLimit) {
        super(id, name, "student",  3);
        
        
        if(grade<0 || grade>12){
            System.out.println("grade must be from 1 to 12");
        }
        this.grade=grade;
    }

    public int getGrade() {
        return grade;
    }
     @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
