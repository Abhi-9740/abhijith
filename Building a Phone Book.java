import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

public class PhoneBook {
    static ArrayList<Contact> contacts = new ArrayList<>();

    public static void addContact(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        contacts.add(new Contact(name, phone));
        System.out.println("Contact Added Successfully!");
    }

    public static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        System.out.println("\nContact List:");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i).name + " - " + contacts.get(i).phone);
        }
    }

    public static void searchContact(Scanner sc) {
        System.out.print("Enter Name to Search: ");
        String name = sc.nextLine();

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + c.name + " - " + c.phone);
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    public static void deleteContact(Scanner sc) {
        System.out.print("Enter Name to Delete: ");
        String name = sc.nextLine();

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                contacts.remove(c);
                System.out.println("Contact Deleted!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- PhoneBook Menu ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addContact(sc);
                    break;
                case 2:
                    viewContacts();
                    break;
                case 3:
                    searchContact(sc);
                    break;
                case 4:
                    deleteContact(sc);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}

Code Explanation : 


 Project Description
This project is a console-based PhoneBook Management System developed using Java. It demonstrates 
core programming concepts such as Object-Oriented Programming (OOP), dynamic data structures, and user interaction via console input.

The system allows users to efficiently:

Add new contacts

View saved contacts

Search contacts by name

Delete contacts

Design Approach & Logic


   1. Object-Oriented Design


The program follows a class-based design:

Contact class → represents a single contact entity

PhoneBook class → handles all operations and logic

 This separation ensures:

Clean code structure

Easy scalability

Better readability



 2. Data Structure Used
 ArrayList
Java

static ArrayList<Contact> contacts = new ArrayList<>();
✔ Why ArrayList?
Dynamic in size (no fixed limit)

Efficient insertion and deletion

Easy traversal using loops

 This makes it ideal for managing a list of contacts.



 3. Contact Class (Data Model)
Java

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}
 Logic Used:
Encapsulates contact details into a single object

Constructor initializes values at object creation

Acts as a data container (model class)



 4. Add Contact Logic
Java

contacts.add(new Contact(name, phone));
 Steps:
Take input from user

Create a new object

Store it in ArrayList

 Concept Used:
Object creation

Dynamic insertion



5. View Contacts Logic
Java

for (int i = 0; i < contacts.size(); i++)
Steps:
Check if list is empty

Traverse list using loop

Display each contact

 Concept Used:
Iteration

Index-based access



6. Search Contact Logic
Java

if (c.name.equalsIgnoreCase(name))
Steps:
Take name input

Traverse list

Compare names

Why equalsIgnoreCase()?
Makes search case-insensitive

Improves user experience



 7. Delete Contact Logic
Java

contacts.remove(c);
 Steps:
Search for contact

Remove matching object

Exit after deletion

Concept Used:
Object removal from ArrayList

Enhanced for-loop traversal



 8. Menu-Driven Program Logic
Java

do {
   
} while (choice != 5);
Why do-while loop?
Ensures menu runs at least once

Continues until user selects Exit



 9. Switch-Case Control Flow
Java

switch (choice)
Purpose:
Executes specific operation based on user input

Improves readability over multiple if-else conditions



 10. Input Handling
Java

Scanner sc = new Scanner(System.in);
Logic:
Accepts user input dynamically

Uses nextLine() to handle full string input



 Key Concepts Implemented
Object-Oriented Programming (OOP)

Classes and Objects

ArrayList (Java Collections Framework)

Loops (for, do-while)

Conditional Statements (if-else, switch)

String Handling (equalsIgnoreCase)



Features
Simple and interactive CLI interface

Efficient contact storage using dynamic memory

Case-insensitive search

Easy to extend with new features



 Limitations
No data persistence (data lost after exit)

No duplicate handling

No phone number validation

Linear search (less efficient for large data)



Future Enhancements
File handling or database integration

Update contact feature

Sorting contacts (A–Z)

GUI using Java Swing / JavaFX



 Conclusion
This project effectively demonstrates how basic data structures and OOP principles can be used to build a real-world application. It serves as a strong foundation for understanding Java collections, user input handling, and program flow control.





