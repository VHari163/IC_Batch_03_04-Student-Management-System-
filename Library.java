
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Library extends LibraryOperations {

    Scanner sc = new Scanner(System.in);

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<LibraryMember> members = new ArrayList<>();

    HashMap<Integer, Book> bookMap = new HashMap<>();

    LinkedHashMap<Integer, IssueRecord> issueRecords =
            new LinkedHashMap<>();

    HashSet<Integer> issuedBookIds = new HashSet<>();

    int nextMemberId = 1001;

    // 1. Add Book
    @Override
    void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID Already Exists...!");
            return;
        }

        if (book.getAvailableCopies() < 0) {
            System.out.println("Invalid Book Copies...!");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully...!");
    }

    // 2. Display All Books
    @Override
    void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available...!");
            return;
        }

        System.out.println("\n------ LIBRARY BOOKS ------");

        for (Book book : books) {
            book.displayBook();
        }

        System.out.println("Total Books: " + books.size());

        System.out.println("\nBooks with Zero Available Copies:");

        boolean found = false;

        for (Book book : books) {

            if (book.getAvailableCopies() == 0) {
                System.out.println(book.getBookName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Unavailable Books...!");
        }
    }

    // 3. Search Book
    void searchBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        if (bookMap.containsKey(id)) {

            System.out.println("Book Found...!");

            Book book = bookMap.get(id);
            book.displayBook();

        } else {
            System.out.println("Book Not Found...!");
        }
    }

    // 4. Register Student
    void registerStudent() {

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        if (year < 1 || year > 4) {
            System.out.println("Invalid Year...!");
            return;
        }

        Student student = new Student(
                nextMemberId++, name, contact, department, year);

        members.add(student);

        System.out.println("Student Registered Successfully...!");
        System.out.println("Generated Member ID: " + student.getMemberId());
    }

    // 5. Register Faculty
    void registerFaculty() {

        sc.nextLine();

        System.out.print("Enter Faculty Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        Faculty faculty = new Faculty(
                nextMemberId++, name, contact, department, designation);

        members.add(faculty);

        System.out.println("Faculty Registered Successfully...!");
        System.out.println("Generated Member ID: " + faculty.getMemberId());
    }

    // 6. Display All Members
    void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No Members Registered...!");
            return;
        }

        System.out.println("\n------ LIBRARY MEMBERS ------");

        for (LibraryMember member : members) {

            // Runtime polymorphism
            member.displayMemberDetails();

        }

        System.out.println("Total Members: " + members.size());
    }

    // 7. Search Member
    void searchMember() {

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();

        for (LibraryMember member : members) {

            if (member.getMemberId() == id) {

                System.out.println("Member Found...!");

                member.displayMemberDetails();
                return;
            }
        }

        System.out.println("Member Not Found...!");
    }

    // 8. Issue Book
    @Override
    void issueBook(int bookId, int memberId) {

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book Not Found...!");
            return;
        }

        LibraryMember selectedMember = null;

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                selectedMember = member;
                break;
            }
        }

        if (selectedMember == null) {
            System.out.println("Member Not Found...!");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No Copies Available...!");
            return;
        }

        int recordId = 1;

        if (!issueRecords.isEmpty()) {
            recordId = issueRecords.keySet().stream()
                    .max(Integer::compareTo).get() + 1;
        }

        IssueRecord record = new IssueRecord(
                memberId,
                bookId,
                book.getBookName(),
                selectedMember.getMemberName()
        );

        issueRecords.put(recordId, record);

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        issuedBookIds.add(bookId);

        System.out.println("\nBook Issued Successfully...!");
        System.out.println("Member: " + selectedMember.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    // 9. Return Book
    @Override
    void returnBook(int bookId, int memberId) {

        IssueRecord activeRecord = null;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId &&
                record.getMemberId() == memberId &&
                record.getStatus().equals("Active")) {

                activeRecord = record;
                break;
            }
        }

        if (activeRecord == null) {
            System.out.println("No Active Issue Record Found...!");
            return;
        }

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book Not Found...!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        activeRecord.setStatus("Returned");

        // Check whether another active issue exists for this book
        boolean stillIssued = false;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId &&
                record.getStatus().equals("Active")) {

                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("Book Returned Successfully...!");
        System.out.println("Book Name: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    // 10. Display Issued Books
    void displayIssuedBooks() {

        if (issueRecords.isEmpty()) {
            System.out.println("No Issue Records Available...!");
            return;
        }

        System.out.println("\n------ ISSUE RECORDS ------");

        System.out.println("1. Display All Records");
        System.out.println("2. Display Active Records");

        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();

        boolean found = false;

        for (IssueRecord record : issueRecords.values()) {

            if (choice == 1 ||
                (choice == 2 && record.getStatus().equals("Active"))) {

                record.displayRecord();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Active Issue Records...!");
        }
    }

    // 11. Library Statistics
    void libraryReport() {

        int totalCopies = 0;
        int activeIssues = 0;
        int unavailableBooks = 0;

        for (Book book : books) {

            totalCopies += book.getAvailableCopies();

            if (book.getAvailableCopies() == 0) {
                unavailableBooks++;
            }
        }

        for (IssueRecord record : issueRecords.values()) {

            if (record.getStatus().equals("Active")) {
                activeIssues++;
            }
        }

        System.out.println("\n------ LIBRARY STATISTICS ------");

        System.out.println("Total Books Registered: " + books.size());
        System.out.println("Total Registered Members: " + members.size());
        System.out.println("Total Active Issue Records: " + activeIssues);
        System.out.println("Total Available Copies: " + totalCopies);
        System.out.println("Books Currently Unavailable: " + unavailableBooks);
        System.out.println("Unique Issued Book IDs: " + issuedBookIds.size());
    }

    // Main Menu
    void menu() {

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("       LIBRARY MANAGEMENT SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    if (copies < 0) {
                        System.out.println("Copies Cannot Be Negative...!");
                    } else {

                        Book book = new Book(
                                id, name, author, category, copies);

                        addBook(book);
                    }
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    registerStudent();
                    break;

                case 5:
                    registerFaculty();
                    break;

                case 6:
                    displayMembers();
                    break;

                case 7:
                    searchMember();
                    break;

                case 8:

                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    issueBook(bookId, memberId);
                    break;

                case 9:

                    System.out.print("Enter Member ID: ");
                    memberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();

                    returnBook(bookId, memberId);
                    break;

                case 10:
                    displayIssuedBooks();
                    break;

                case 11:
                    libraryReport();
                    break;

                case 12:
                    System.out.println("Thank You for Using Library Management System...!");
                    break;

                default:
                    System.out.println("Invalid Choice...!");
            }

        } while (choice != 12);
    }
}
