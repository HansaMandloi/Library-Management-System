package com;
import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Library lib = new Library();
		
		  // ----- Add Books -----
        System.out.print("How many books to add? ");
        int bookCount = sc.nextInt();
        sc.nextLine(); // consume newline
        for (int i = 0; i < bookCount; i++) {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();
            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();
            lib.addBook(new Book(id, title, author));
        }

        // ----- Add Members -----
        System.out.print("\nHow many members to register? ");
        int memberCount = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < memberCount; i++) {
            System.out.print("Enter Member ID: ");
            int mid = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Member Name: ");
            String name = sc.nextLine();
            lib.registerMember(new Member(mid, name));
        }
        
     // ----- Menu -----
        int choice;
        do {
            System.out.println("\n1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> lib.showBooks();
                case 2 -> {
                    System.out.print("Enter Book ID to issue: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    lib.issueBook(bId, mId);
                }
                case 3 -> {
                    System.out.print("Enter Book ID to return: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    lib.returnBook(bId, mId);
                }
                case 4 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 4);

        sc.close();


	}

}
