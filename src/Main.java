import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 7) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Remove Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // clears the leftover newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter book ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter author: ");
                        String author = scanner.nextLine();
                        library.addBook(id, title, author);
                        break;
                    case 2:
                        library.viewBooks();
                        break;
                    case 3:
                        System.out.print("Search by 1. ID or 2. Title: ");
                        int searchType = scanner.nextInt();
                        scanner.nextLine();
                        if (searchType == 1) {
                            System.out.print("Enter book ID: ");
                            library.searchById(scanner.nextInt());
                            scanner.nextLine();
                        } else if (searchType == 2) {
                            System.out.print("Enter title: ");
                            library.searchByTitle(scanner.nextLine());
                        } else {
                            System.out.println("Invalid search option.");
                        }
                        break;
                    case 4:
                        System.out.print("Enter book ID to issue: ");
                        library.issueBook(scanner.nextInt());
                        scanner.nextLine();
                        break;
                    case 5:
                        System.out.print("Enter book ID to return: ");
                        library.returnBook(scanner.nextInt());
                        scanner.nextLine();
                        break;
                    case 6:
                        System.out.print("Enter book ID to remove: ");
                        library.removeBook(scanner.nextInt());
                        scanner.nextLine();
                        break;
                    case 7:
                        System.out.println("Thank you for using the library system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1-7.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // clears the bad input
                choice = 0;
            }
        }
        scanner.close();
    }
}