// Library Management System - Java
// This code contains intentional issues for static analysis

import java.util.*;
import java.io.*;
import java.sql.*;

// Poor class naming (should be LibrarySystem)
public class library {
    
    // Public fields instead of private (encapsulation violation)
    public String name;
    public static ArrayList<Book> books = new ArrayList<>();
    
    // Hardcoded credentials (SECURITY ISSUE)
    private static final String DB_URL = "jdbc:mysql://localhost:3306/library";
    private static final String DB_USER = "admin";
    private static final String DB_PASS = "password123";  // Hardcoded password
    
    // Inner class with issues
    static class Book {
        String title;
        String author;
        int year;
        
        // No proper constructor
        Book(String t, String a, int y) {
            title = t;
            author = a;
            year = y;
        }
        
        // Missing @Override annotation
        public String toString() {
            return title + " by " + author + " (" + year + ")";
        }
    }
    
    // SQL Injection vulnerability
    public static void searchBook(String title) {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            Statement stmt = conn.createStatement();
            
            // VULNERABLE: SQL Injection possible
            String query = "SELECT * FROM books WHERE title = '" + title + "'";
            ResultSet rs = stmt.executeQuery(query);
            
            while(rs.next()) {
                System.out.println(rs.getString("title"));
            }
            
            // Resource leak - no close() in finally block
            rs.close();
            stmt.close();
            conn.close();
            
        } catch(SQLException e) {
            e.printStackTrace();  // Information disclosure
        }
    }
    
    // File handling without proper error handling
    public static void saveBooks() {
        try {
            FileWriter fw = new FileWriter("books.txt");
            for(Book b : books) {
                fw.write(b.toString() + "\n");
            }
            fw.close();  // Not in finally - resource leak if exception
        } catch(IOException e) {
            // Empty catch block - code smell
        }
    }
    
    // Unused method
    private static void unusedMethod() {
        System.out.println("This method is never called");
    }
    
    // Poor error handling
    public static void divideBooks(int total, int sections) {
        int booksPerSection = total / sections;  // No check for sections == 0
        System.out.println("Books per section: " + booksPerSection);
    }
    
    // Magic numbers
    public static void processBooks() {
        for(int i = 0; i < 100; i++) {  // Magic number
            // Do something
        }
        
        if(books.size() > 50) {  // Magic number
            System.out.println("Too many books");
        }
    }
    
    // Complexity issues - too many nested conditions
    public static void complexMethod(int age, boolean isMember, int booksCount) {
        if(age > 18) {
            if(isMember) {
                if(booksCount < 5) {
                    if(books.size() > 0) {
                        System.out.println("Can borrow");
                    } else {
                        System.out.println("No books available");
                    }
                } else {
                    System.out.println("Already borrowed maximum");
                }
            } else {
                System.out.println("Not a member");
            }
        } else {
            System.out.println("Too young");
        }
    }
    
    // Deprecated method usage
    @SuppressWarnings("deprecation")
    public static void useDeprecated() {
        Date d = new Date(2024, 1, 1);  // Deprecated constructor
        System.out.println(d.toGMTString());  // Deprecated method
    }
    
    // Main method with poor structure
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Infinite loop
        while(true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Save Books");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline
            
            switch(choice) {
                case 1:
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();
                    
                    books.add(new Book(title, author, year));
                    break;
                    
                case 2:
                    System.out.print("Search title: ");
                    String search = scanner.nextLine();
                    searchBook(search);
                    break;
                    
                case 3:
                    saveBooks();
                    break;
                    
                case 4:
                    System.exit(0);  // Abrupt termination
                    
                // Missing default case
            }
        }
        
        // Scanner never closed - resource leak
    }
}
