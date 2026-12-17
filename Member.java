/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;



/**
 *
 * @author Ahmed abdelhafez
 */
public class Member {
    
 private final int id;
    private final String name;
    private final String typeName;
  private final  int borrowingLimit;
    private int heldCount;   

    public Member(int id, String name, String typeName, int borrowingLimit) {
      if(id<=0){
          System.out.println("id must be positive");
      }  
      if(name==null || name.trim().isEmpty()){
          System.out.println("name connet be blank");
      }
      
      if (typeName == null || typeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Type name cannot be blank.");
        }
        if (borrowingLimit <= 0) {
            throw new IllegalArgumentException("Borrowing limit must be positive.");
        }
      
      
      
        
        
        this.id = id;
        this.name = name.trim();
        this.typeName = typeName.trim();
        this.borrowingLimit = borrowingLimit;
        this.heldCount = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    public int getHeldCount() {
        return heldCount;
    }
    
    
    public boolean canBorrow(){
        
   return heldCount < borrowingLimit;
   
        
    }
    
    public void addBorrowed() {
        if (canBorrow()) {
            heldCount++;
        }
    }
    
    
  public void removeBorrowed() {
        if (heldCount > 0) {
            heldCount--;
        }
    }
  
   public String getExtraDetail() {
        return "";
    }
  
  
 public String getSummary() {
        String extra = getExtraDetail();
        String extraPart = extra.isEmpty() ? "" : " | " + extra;
        return typeName + " | ID: " + id + " | Name: " + name + extraPart + " | Held: " + heldCount + "/" + borrowingLimit;
    }  
    
    
    
    
    
    
    
    
    
    
    
}
