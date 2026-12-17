/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.librarymanagementsystem;



/**
 *
 * @author Ahmed abdelhafez
 */
public class Library {
    
     private final LibraryItem[] items;
    private final Member[] members;
    private int itemCount;
    private int memberCount;

    public Library() {
        this.items = new LibraryItem[10];
        this.members = new Member[10];
        this.itemCount = 0;
        this.memberCount = 0;
    }

    public boolean isItemFull() {
        return itemCount >= items.length;
    }
    public boolean isMemberFull() {
        return memberCount >= members.length;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }
    
      public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }
      
      
       public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Error: Item cannot be null.");
            return false;
        }
        if (isItemFull()) {
            System.out.println("Error: Library item storage is full (maximum 10 items).");
            return false;
        }
        if (findItem(item.getId()) != null) {
            System.out.println("Error: Catalogue ID " + item.getId() + " already exists.");
            return false;
        }
        items[itemCount] = item;
        itemCount++;
        return true;
    }
    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Error: Member cannot be null.");
            return false;
        }
        if (isMemberFull()) {
            System.out.println("Error: Member register is full (maximum 10 members).");
            return false;
        }
        if (findMember(member.getId()) != null) {
            System.out.println("Error: Membership ID " + member.getId() + " already exists.");
            return false;
        }
        members[memberCount] = member;
        memberCount++;
        return true;
    }

 public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Cannot borrow: Member ID " + memberId + " not found.");
            return false;
        }

        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Cannot borrow: Item ID " + itemId + " not found.");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Cannot borrow: Item is already borrowed by Member ID " + item.getBorrowerMemberId() + ".");
            return false;
        }    
    if (!member.canBorrow()) {
            System.out.println("Cannot borrow: Member has reached their limit (" + member.getBorrowingLimit() + " items).");
            return false;
        }

        if (item.borrowBy(memberId)) {
            member.addBorrowed();
            return true;
        }
        return false;
    }
 
  public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Cannot return: Member ID " + memberId + " not found.");
            return -1;
        }

        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Cannot return: Item ID " + itemId + " not found.");
            return -1;
        }

        if (daysLate < 0) {
            System.out.println("Cannot return: Late days cannot be negative.");
            return -1;
        }

        if (item.isAvailable()) {
            System.out.println("Cannot return: This item is not currently borrowed.");
            return -1;
        }
    
    if (item.getborrowermemberid() != memberId) {
            System.out.println("Cannot return: Item is held by Member ID " + item.getBorrowerMemberId() + ", not " + memberId + ".");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        if (item.returnBy(memberId)) {
            member.removeBorrowed();
            return fee;
        }
        return -1;
    }
   public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items currently stored in the library.");
            return;
        }
        System.out.println("\n--- Library Items (" + itemCount + "/10) ---");
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members currently registered in the library.");
            return;
        }
        System.out.println("\n--- Registered Members (" + memberCount + "/10) ---");
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
    
    
    
}
