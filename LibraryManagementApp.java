import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Book Class
class Book {
    private String isbn;
    private String title;
    private String author;
    private String category;
    private boolean isAvailable;
    private String borrowedBy;
    private LocalDate borrowDate;
    
    public Book(String isbn, String title, String author, String category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isAvailable = true;
        this.borrowedBy = null;
        this.borrowDate = null;
    }
    
    // Getters and Setters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return isAvailable; }
    public String getBorrowedBy() { return borrowedBy; }
    public LocalDate getBorrowDate() { return borrowDate; }
    
    public void setAvailable(boolean available) { this.isAvailable = available; }
    public void setBorrowedBy(String borrowedBy) { this.borrowedBy = borrowedBy; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }
    
    @Override
    public String toString() {
        return String.format("ISBN: %s | Title: %s | Author: %s | Category: %s | Status: %s",
            isbn, title, author, category, isAvailable ? "Available" : "Borrowed");
    }
}

// Member Class
class Member {
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private List<String> borrowedBooks;
    private LocalDate membershipDate;
    
    public Member(String memberId, String name, String email, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.borrowedBooks = new ArrayList<>();
        this.membershipDate = LocalDate.now();
    }
    
    // Getters
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }
    public LocalDate getMembershipDate() { return membershipDate; }
    
    public void addBorrowedBook(String isbn) {
        borrowedBooks.add(isbn);
    }
    
    public void removeBorrowedBook(String isbn) {
        borrowedBooks.remove(isbn);
    }
    
    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Email: %s | Phone: %s | Books Borrowed: %d",
            memberId, name, email, phone, borrowedBooks.size());
    }
}

// Library Management System Class
class LibraryManagementSystem {
    private Map<String, Book> books;
    private Map<String, Member> members;
    private static final int MAX_BORROW_DAYS = 14;
    private static final int MAX_BOOKS_PER_MEMBER = 5;
    private static final double FINE_PER_DAY = 2.0;
    
    public LibraryManagementSystem() {
        books = new HashMap<>();
        members = new HashMap<>();
        loadSampleData();
    }
    
    private void loadSampleData() {
        // Add sample books
        addBook(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", "Fiction"));
        addBook(new Book("B002", "To Kill a Mockingbird", "Harper Lee", "Fiction"));
        addBook(new Book("B003", "1984", "George Orwell", "Science Fiction"));
        addBook(new Book("B004", "Pride and Prejudice", "Jane Austen", "Romance"));
        addBook(new Book("B005", "The Catcher in the Rye", "J.D. Salinger", "Fiction"));
        addBook(new Book("B006", "Java Programming", "Herbert Schildt", "Technology"));
        addBook(new Book("B007", "Data Structures", "Robert Sedgewick", "Technology"));
        
        // Add sample members
        addMember(new Member("M001", "Alice Johnson", "alice@email.com", "123-456-7890"));
        addMember(new Member("M002", "Bob Smith", "bob@email.com", "234-567-8901"));
    }
    
    // Book Management
    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }
    
    public void removeBook(String isbn) {
        if (books.containsKey(isbn)) {
            Book book = books.get(isbn);
            if (!book.isAvailable()) {
                System.out.println("Cannot remove book. It is currently borrowed.");
                return;
            }
            books.remove(isbn);
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book not found!");
        }
    }
    
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n=== ALL BOOKS ===");
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }
    
    public void searchBooks(String keyword) {
        System.out.println("\n=== SEARCH RESULTS ===");
        boolean found = false;
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(keyword.toLowerCase()) ||
                book.getCategory().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found matching: " + keyword);
        }
    }
    
    // Member Management
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }
    
    public void removeMember(String memberId) {
        if (members.containsKey(memberId)) {
            Member member = members.get(memberId);
            if (!member.getBorrowedBooks().isEmpty()) {
                System.out.println("Cannot remove member. They have borrowed books.");
                return;
            }
            members.remove(memberId);
            System.out.println("Member removed successfully!");
        } else {
            System.out.println("Member not found!");
        }
    }
    
    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        System.out.println("\n=== ALL MEMBERS ===");
        for (Member member : members.values()) {
            System.out.println(member);
        }
    }
    
    // Borrow and Return Operations
    public void borrowBook(String memberId, String isbn) {
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found!");
            return;
        }
        if (!books.containsKey(isbn)) {
            System.out.println("Book not found!");
            return;
        }
        
        Member member = members.get(memberId);
        Book book = books.get(isbn);
        
        if (!book.isAvailable()) {
            System.out.println("Book is already borrowed!");
            return;
        }
        
        if (member.getBorrowedBooks().size() >= MAX_BOOKS_PER_MEMBER) {
            System.out.println("Member has reached maximum borrow limit!");
            return;
        }
        
        book.setAvailable(false);
        book.setBorrowedBy(memberId);
        book.setBorrowDate(LocalDate.now());
        member.addBorrowedBook(isbn);
        
        System.out.println("Book borrowed successfully!");
        System.out.println("Due date: " + LocalDate.now().plusDays(MAX_BORROW_DAYS));
    }
    
    public void returnBook(String isbn) {
        if (!books.containsKey(isbn)) {
            System.out.println("Book not found!");
            return;
        }
        
        Book book = books.get(isbn);
        if (book.isAvailable()) {
            System.out.println("This book was not borrowed!");
            return;
        }
        
        Member member = members.get(book.getBorrowedBy());
        long daysOverdue = ChronoUnit.DAYS.between(
            book.getBorrowDate().plusDays(MAX_BORROW_DAYS),
            LocalDate.now()
        );
        
        book.setAvailable(true);
        member.removeBorrowedBook(isbn);
        
        System.out.println("Book returned successfully!");
        
        if (daysOverdue > 0) {
            double fine = daysOverdue * FINE_PER_DAY;
            System.out.printf("Book returned %d days late. Fine: $%.2f%n", daysOverdue, fine);
        }
        
        book.setBorrowedBy(null);
        book.setBorrowDate(null);
    }
    
    public void displayBorrowedBooks(String memberId) {
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found!");
            return;
        }
        
        Member member = members.get(memberId);
        List<String> borrowedBooks = member.getBorrowedBooks();
        
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed by this member.");
            return;
        }
        
        System.out.println("\n=== BOOKS BORROWED BY " + member.getName() + " ===");
        for (String isbn : borrowedBooks) {
            Book book = books.get(isbn);
            long daysBorrowed = ChronoUnit.DAYS.between(book.getBorrowDate(), LocalDate.now());
            System.out.println(book);
            System.out.println("Borrowed on: " + book.getBorrowDate() + " (" + daysBorrowed + " days ago)");
            System.out.println("Due date: " + book.getBorrowDate().plusDays(MAX_BORROW_DAYS));
            System.out.println("---");
        }
    }
    
    public void displayStatistics() {
        int totalBooks = books.size();
        int availableBooks = (int) books.values().stream().filter(Book::isAvailable).count();
        int borrowedBooks = totalBooks - availableBooks;
        int totalMembers = members.size();
        
        System.out.println("\n=== LIBRARY STATISTICS ===");
        System.out.println("Total Books: " + totalBooks);
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("Total Members: " + totalMembers);
    }
}

// Main Class
public class LibraryManagementApp {
    private static Scanner scanner = new Scanner(System.in);
    private static LibraryManagementSystem lms = new LibraryManagementSystem();
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addNewBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    lms.displayAllBooks();
                    break;
                case 4:
                    searchBooks();
                    break;
                case 5:
                    addNewMember();
                    break;
                case 6:
                    removeMember();
                    break;
                case 7:
                    lms.displayAllMembers();
                    break;
                case 8:
                    borrowBook();
                    break;
                case 9:
                    returnBook();
                    break;
                case 10:
                    displayMemberBooks();
                    break;
                case 11:
                    lms.displayStatistics();
                    break;
                case 12:
                    System.out.println("Thank you for using the Library Management System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("              MAIN MENU");
        System.out.println("========================================");
        System.out.println("BOOK MANAGEMENT:");
        System.out.println("  1. Add New Book");
        System.out.println("  2. Remove Book");
        System.out.println("  3. Display All Books");
        System.out.println("  4. Search Books");
        System.out.println("\nMEMBER MANAGEMENT:");
        System.out.println("  5. Add New Member");
        System.out.println("  6. Remove Member");
        System.out.println("  7. Display All Members");
        System.out.println("\nTRANSACTIONS:");
        System.out.println("  8. Borrow Book");
        System.out.println("  9. Return Book");
        System.out.println(" 10. Display Member's Borrowed Books");
        System.out.println("\nREPORTS:");
        System.out.println(" 11. Display Statistics");
        System.out.println(" 12. Exit");
        System.out.println("========================================");
    }
    
    private static void addNewBook() {
        System.out.println("\n--- ADD NEW BOOK ---");
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter Category: ");
        String category = scanner.nextLine();
        
        Book book = new Book(isbn, title, author, category);
        lms.addBook(book);
        System.out.println("Book added successfully!");
    }
    
    private static void removeBook() {
        System.out.print("\nEnter ISBN of book to remove: ");
        String isbn = scanner.nextLine();
        lms.removeBook(isbn);
    }
    
    private static void searchBooks() {
        System.out.print("\nEnter search keyword (title/author/category): ");
        String keyword = scanner.nextLine();
        lms.searchBooks(keyword);
    }
    
    private static void addNewMember() {
        System.out.println("\n--- ADD NEW MEMBER ---");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        Member member = new Member(memberId, name, email, phone);
        lms.addMember(member);
        System.out.println("Member added successfully!");
    }
    
    private static void removeMember() {
        System.out.print("\nEnter Member ID to remove: ");
        String memberId = scanner.nextLine();
        lms.removeMember(memberId);
    }
    
    private static void borrowBook() {
        System.out.print("\nEnter Member ID: ");
        String memberId = scanner.nextLine();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
        lms.borrowBook(memberId, isbn);
    }
    
    private static void returnBook() {
        System.out.print("\nEnter Book ISBN: ");
        String isbn = scanner.nextLine();
        lms.returnBook(isbn);
    }
    
    private static void displayMemberBooks() {
        System.out.print("\nEnter Member ID: ");
        String memberId = scanner.nextLine();
        lms.displayBorrowedBooks(memberId);
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return input;
    }
}