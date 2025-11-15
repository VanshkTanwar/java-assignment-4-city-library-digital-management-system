import java.io.*;
import java.util.*;

// ====================== BOOK CLASS ======================
class Book implements Serializable, Comparable<Book> {
    private int bookId;
    private String title;
    private String author;
    private String category;
    private boolean isIssued;

    public Book(int bookId, String title, String author, String category) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isIssued = false;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public boolean isIssued() { return isIssued; }

    public void markAsIssued() { isIssued = true; }
    public void markAsReturned() { isIssued = false; }

    public void displayBookDetails() {
        System.out.println("\n--- Book Details ---");
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Issued: " + (isIssued ? "Yes" : "No"));
    }

    @Override
    public int compareTo(Book b) {
        return this.title.compareToIgnoreCase(b.title);
    }
}

// ====================== MEMBER CLASS ======================
class Member implements Serializable {
    private int memberId;
    private String name;
    private String email;
    private List<Integer> issuedBooks;

    public Member(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.issuedBooks = new ArrayList<>();
    }

    public int getMemberId() { return memberId; }
    public List<Integer> getIssuedBooks() { return issuedBooks; }

    public void addIssuedBook(int bookId) {
        issuedBooks.add(bookId);
    }

    public void returnIssuedBook(int bookId) {
        issuedBooks.remove(Integer.valueOf(bookId));
    }

    public void displayMemberDetails() {
        System.out.println("\n--- Member Details ---");
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Issued Books: " + issuedBooks);
    }
}

// ====================== LIBRARY MANAGER ======================
class LibraryManager {
    private Map<Integer, Book> books;
    private Map<Integer, Member> members;
    private Set<String> categories;

    public LibraryManager() {
        books = new HashMap<>();
        members = new HashMap<>();
        categories = new HashSet<>();
        loadFromFile();
    }

    // ---------- Add Book ----------
    public void addBook(Book book) {
        books.put(book.getBookId(), book);
        categories.add(book.getCategory());
        System.out.println("Book added successfully!");
    }

    // ---------- Add Member ----------
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        System.out.println("Member added successfully!");
    }

    // ---------- Issue Book ----------
    public void issueBook(int bookId, int memberId) {
        if (!books.containsKey(bookId)) {
            System.out.println("Book not found!");
            return;
        }
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found!");
            return;
        }

        Book b = books.get(bookId);

        if (b.isIssued()) {
            System.out.println("Book is already issued!");
            return;
        }

        b.markAsIssued();
        members.get(memberId).addIssuedBook(bookId);

        System.out.println("Book issued successfully!");
    }

    // ---------- Return Book ----------
    public void returnBook(int bookId, int memberId) {
        if (!books.containsKey(bookId) || !members.containsKey(memberId)) {
            System.out.println("Invalid Book/Member ID!");
            return;
        }

        Book b = books.get(bookId);
        b.markAsReturned();
        members.get(memberId).returnIssuedBook(bookId);

        System.out.println("Book returned successfully!");
    }

    // ---------- Search ----------
    public void searchBooks(String keyword) {
        System.out.println("\nSearch Results:");
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                b.displayBookDetails();
            }
        }
    }

    // ---------- Sort ----------
    public void sortBooks() {
        List<Book> list = new ArrayList<>(books.values());
        Collections.sort(list);

        System.out.println("\nSorted Books:");
        for (Book b : list) {
            b.displayBookDetails();
        }
    }

    // ---------- File Save ----------
    public void saveToFile() {
        try {
            ObjectOutputStream o1 = new ObjectOutputStream(new FileOutputStream("books.dat"));
            ObjectOutputStream o2 = new ObjectOutputStream(new FileOutputStream("members.dat"));

            o1.writeObject(books);
            o2.writeObject(members);

            o1.close();
            o2.close();

            System.out.println("Data saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    // ---------- File Load ----------
    public void loadFromFile() {
        try {
            ObjectInputStream i1 = new ObjectInputStream(new FileInputStream("books.dat"));
            ObjectInputStream i2 = new ObjectInputStream(new FileInputStream("members.dat"));

            books = (Map<Integer, Book>) i1.readObject();
            members = (Map<Integer, Member>) i2.readObject();

            i1.close();
            i2.close();

        } catch (Exception e) {
            // ignore if no file exists
        }
    }
}

// ====================== MAIN CLASS ======================
public class LibraryApp {
    public static void main(String[] args) {

        LibraryManager lm = new LibraryManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= LIBRARY MENU =========");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Books");
            System.out.println("6. Sort Books");
            System.out.println("7. Save & Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine(); // skip newline

            switch (ch) {
                case 1:
                    System.out.print("Book ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Title: ");
                    String t = sc.nextLine();
                    System.out.print("Author: ");
                    String a = sc.nextLine();
                    System.out.print("Category: ");
                    String c = sc.nextLine();
                    lm.addBook(new Book(id, t, a, c));
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    int mid = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    lm.addMember(new Member(mid, name, email));
                    break;

                case 3:
                    System.out.print("Book ID: ");
                    int bid = sc.nextInt();
                    System.out.print("Member ID: ");
                    int mmid = sc.nextInt();
                    lm.issueBook(bid, mmid);
                    break;

                case 4:
                    System.out.print("Book ID: ");
                    int rb = sc.nextInt();
                    System.out.print("Member ID: ");
                    int rm = sc.nextInt();
                    lm.returnBook(rb, rm);
                    break;

                case 5:
                    System.out.print("Keyword: ");
                    String key = sc.nextLine();
                    lm.searchBooks(key);
                    break;

                case 6:
                    lm.sortBooks();
                    break;

                case 7:
                    lm.saveToFile();
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

