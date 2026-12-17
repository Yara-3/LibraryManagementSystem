/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;


/**
 *
 * @author Ahmed abdelhafez
 */
public class Book extends LibraryItem
{
private final String author;


 public Book(int id, String title, String author) {
        super(id, title, "Book", 0.50);
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be blank.");
        }
        this.author = author.trim();
    }

    public String getAuthor() {
        return author;
    }
   
    @Override
    public String getExtraDetail() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
