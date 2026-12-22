import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    // Finds a book by ID, returns null if not found
    private Book findById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    public void addBook(int bookId, String title, String author) {
        if (findById(bookId) != null) {
            System.out.println("A book with ID " + bookId + " already exists.");
            return;
        }
        books.add(new Book(bookId, title, author));
        System.out.println("Book added successfully.");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void searchById(int bookId) {
        Book book = findById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
        } else {
            System.out.println(book);
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No book found with that title.");
        }
    }

    public void issueBook(int bookId) {
        Book book = findById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
        } else if (!book.isAvailable()) {
            System.out.println("Book is already issued.");
        } else {
            book.setAvailable(false);
            System.out.println("Book Issued Successfully.");
            System.out.println("Book ID: " + book.getBookId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Status: Issued");
        }
    }

    public void returnBook(int bookId) {
        Book book = findById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
        } else if (book.isAvailable()) {
            System.out.println("This book was not issued.");
        } else {
            book.setAvailable(true);
            System.out.println("Book returned successfully.");
        }
    }

    public void removeBook(int bookId) {
        Book book = findById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
        } else {
            books.remove(book);
            System.out.println("Book removed successfully.");
        }
    }
}