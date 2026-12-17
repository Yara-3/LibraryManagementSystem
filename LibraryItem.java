/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;


/**
 *
 * @author Ahmed abdelhafez
 */
public abstract class LibraryItem {
    
     private  int id;
    private String title;
    private String typeName;
    private double dailyLateFee;
    private int borrowermemberid;
    
    public boolean isAvailable(){
         return borrowermemberid==0;
    }
    public boolean borrowBy(int memberId){
        if(memberId>0&&isAvailable()){
            this.borrowermemberid=memberId;
            return true;
            
        }
        return false;
    }
    public boolean returnBy(int memberId){
        
    if (memberId > 0 && this.borrowermemberid == memberId) {
            this.borrowermemberid = 0;
            return true;
        }
        return false;
    }

    public double calculateLateFee(int daysLate){
        if (daysLate <= 0) {
            return 0.00;
        }
        return daysLate * dailyLateFee;
    }
        public abstract String getExtraDetail();
        
        public String getSummary(){
            String statusText = isAvailable() ? "Available" : "Borrowed by Member ID: " + borrowermemberid;
        return "[" + typeName + "] ID: " + id + " | Title: " + title + " | " + getExtraDetail() + " | Status: " + statusText;
    }
        
        
        
        public LibraryItem(int id, String title, String typeName, double dailyLateFee) {
        if (id <= 0) {
            throw new IllegalArgumentException("Catalogue ID must be positive.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be blank.");
        }
        this.id = id;
        this.title = title.trim();
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.borrowermemberid = 0;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public int getBorrowermemberid() {
        return borrowermemberid;
    }

    public String getBorrowerMemberId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getborrowermemberid() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
