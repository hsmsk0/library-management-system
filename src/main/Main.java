package main;

import models.Book;
import models.StudentMember;
import models.StaffMember;
import services.LibrarySystem;

public class Main {
    public static void main(String[] args) {

        LibrarySystem system = new LibrarySystem();

     
        system.addBook(new Book("B001", "Clean Code", "Robert C. Martin"));
        system.addBook(new Book("B002", "Effective Java", "Joshua Bloch"));

        
        system.addMember(new StudentMember("S001", "Ayse"));
        system.addMember(new StaffMember("T001", "Mehmet"));

        
        System.out.println("---- BOOKS ----");
        system.listBooks();

        System.out.println("\n---- MEMBERS ----");
        system.listMembers();

        
        System.out.println("\n---- BORROW ----");
        system.borrowBook("S001", "B001"); 
        system.borrowBook("S001", "B002"); 

        
        System.out.println("\n---- BOOKS AFTER BORROW ----");
        system.listBooks();

        
        System.out.println("\n---- LOANS ----");
        system.listLoans();

        
        System.out.println("\n---- RETURN ----");
        system.returnBook("L1");

        
        System.out.println("\n---- FINAL STATE ----");
        system.listBooks();
        system.listLoans();
    }
}

