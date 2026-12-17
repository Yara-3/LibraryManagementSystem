/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarymanagementsystem;

import java.util.Scanner;


/**
 *
 * @author Ahmed abdelhafez
 */
public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner input = new Scanner(System.in);
        int choice = -1;
      
         while (choice != 0) {
            System.out.println("\n=== Bayt Al Hekma Library ===");
            System.out.println("1. Add item");
            System.out.println("2. Register member");
            System.out.println("3. Display items");
            System.out.println("4. Display members");
            System.out.println("5. Borrow item");
            System.out.println("6. Return item");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
        if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine(); 
                 } else {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine(); 
                continue;
            }
        
        switch (choice) {
                case 1:
                    addItemMenu(library, input);
                    break;
                case 2:
                    registerMemberMenu(library, input);
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    borrowItemMenu(library, input);
                    break;
        
         case 6:
                    returnItemMenu(library, input);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Choose from 0 to 6.");
            }
        }
        input.close();
    }

    public static void addItemMenu(Library library, Scanner input) {
        if (library.isItemFull()) {
            System.out.println("Library is full! Cannot add more items.");
            return;
        }
        
     System.out.println("Choose type: 1-Book | 2-Magazine | 3-DVD");
        if (!input.hasNextInt()) {
            System.out.println("Invalid type! Must be a number.");
            input.nextLine();
            return;
        }
         int type = input.nextInt();
        input.nextLine();

        if (type < 1 || type > 3) {
            System.out.println("Invalid type!");
            return;
        }
         System.out.print("Enter Catalogue ID: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid ID! Must be a number.");
            input.nextLine();
            return;
        }
        int id = input.nextInt();
        input.nextLine();

        if (id <= 0 || library.findItem(id) != null) {
            System.out.println("Error: ID must be positive and unique.");
            return;
        }

        System.out.print("Enter Title: ");
        String title = input.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Error: Title cannot be blank.");
            return;
        }
          LibraryItem item = null;

        if (type == 1) {
            System.out.print("Enter Author: ");
            String author = input.nextLine().trim();
            if (author.isEmpty()) {
                System.out.println("Error: Author cannot be blank.");
                return;
            }
            item = new Book(id, title, author);

        } else if (type == 2) {
            System.out.print("Enter Issue Number: ");
            if (!input.hasNextInt()) {
                System.out.println("Invalid Issue Number!");
                input.nextLine();
                return;
            }
            int issue = input.nextInt();
            input.nextLine();
            if (issue <= 0) {
                System.out.println("Error: Issue number must be greater than 0.");
                return;
            }
            item = new Magazine(id, title, issue);

        } else if (type == 3) {
            System.out.print("Enter Duration (minutes): ");
            if (!input.hasNextInt()) {
                System.out.println("Invalid Duration!");
                input.nextLine();
                return;
            }
            int duration = input.nextInt();
            input.nextLine();
            if (duration <= 0) {
                System.out.println("Error: Duration must be greater than 0.");
                return;
            }
            item = new DVD(id, title, duration);
        }
         if (library.addItem(item)) {
            System.out.println("Added successfully: " + item.getSummary());
        }
    }
     public static void registerMemberMenu(Library library, Scanner input) {
        if (library.isMemberFull()) {
            System.out.println("Members list is full!");
            return;
        }

        System.out.println("Choose member: 1-Student | 2-Teacher");
        if (!input.hasNextInt()) {
            System.out.println("Invalid type! Must be a number.");
            input.nextLine();
            return;
        }
        int type = input.nextInt();
        input.nextLine();

        if (type != 1 && type != 2) {
            System.out.println("Invalid member type!");
            return;
        }
        System.out.print("Enter Membership ID: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid ID! Must be a number.");
            input.nextLine();
            return;
        }
        int id = input.nextInt();
        input.nextLine();

        if (id <= 0 || library.findMember(id) != null) {
            System.out.println("Error: ID must be positive and unique.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = input.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be blank.");
            return;
        }
        Member member = null;

        if (type == 1) {
            System.out.print("Enter Grade (1 to 12): ");
            if (!input.hasNextInt()) {
                System.out.println("Invalid Grade!");
                input.nextLine();
                return;
            }
            int grade = input.nextInt();
            input.nextLine();
            if (grade < 1 || grade > 12) {
                System.out.println("Error: Grade must be between 1 and 12.");
                return;
            }
             member = new Student(id, name, grade);

        } else if (type == 2) {
            System.out.print("Enter Department: ");
            String dept = input.nextLine().trim();
            if (dept.isEmpty()) {
                System.out.println("Error: Department cannot be blank.");
                return;
            }
            member = new Teacher(id, name, dept);
        }

        if (library.registerMember(member)) {
            System.out.println("Registered successfully: " + member.getSummary());
        }
    }
        public static void borrowItemMenu(Library library, Scanner input) {
        System.out.print("Enter Member ID: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid Member ID!");
            input.nextLine();
            return;
        }
        int memberId = input.nextInt();
        input.nextLine();

        System.out.print("Enter Item ID: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid Item ID!");
            input.nextLine();
            return;
        }
         int itemId = input.nextInt();
        input.nextLine();

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Borrowed successfully!");
        }
    }
        public static void returnItemMenu(Library library, Scanner input) {
        System.out.print("Enter Member ID: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid Member ID!");
            input.nextLine();
            return;
        }
        int memberId = input.nextInt();
        input.nextLine();

        System.out.print("Enter Item ID: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid Item ID!");
            input.nextLine();
            return;
        }
        int itemId = input.nextInt();
        input.nextLine();
        System.out.print("Enter Days Late: ");
        if (!input.hasNextInt()) {
            System.out.println("Invalid Days Late!");
            input.nextLine();
            return;
        }
        int daysLate = input.nextInt();
        input.nextLine();

        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.printf("Returned successfully! Late fee: EGP %.2f%n", fee);
        }
    }
}

    
