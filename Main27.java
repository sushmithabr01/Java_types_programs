import java.util.ArrayList;
class Book {
    private int bookId;
    private String bookName;
    private String author;
    private boolean available;
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.available = true;
    }
    public int getBookId() {
        return bookId;
    }
    public String getBookName() {
        return bookName;
    }
    public String getAuthor() {
        return author;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Availability: " +
            (available ? "Available" : "Issued"));
    }
}
class Member {
    private int memberId;
    private String memberName;
    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }
    public int getMemberId() {
        return memberId;
    }
    public String getMemberName() {
        return memberName;
    }
    public void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
    }
}
class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }
    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member registered successfully!");
    }
    public void borrowBook(int bookId, int memberId) {
        Book selectedBook = null;
        Member selectedMember = null;
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                selectedBook = book;
                break;
            }
        }
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                selectedMember = member;
                break;
            }
        }
        if (selectedBook == null) {
            System.out.println("Book not found!");
            return;
        }
        if (selectedMember == null) {
            System.out.println("Member not found!");
            return;
        }
        if (!selectedBook.isAvailable()) {
            System.out.println("Sorry! Book is already issued.");
            return;
        }
        selectedBook.setAvailable(false);
        System.out.println(selectedMember.getMemberName()
            + " borrowed " + selectedBook.getBookName()
            + " successfully!");
    }
    public void returnBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                if (book.isAvailable()) {
                    System.out.println("This book was not issued.");
                    return;
                }
                book.setAvailable(true);
                System.out.println(book.getBookName()
                    + " returned successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }
    public void displayBooks() {
        System.out.println("\n--- Library Book Details ---");
        for (Book book : books) {
            book.displayBook();
            System.out.println("-------------------");
        }
    }
}
public class Main27 {
    public static void main(String[] args) {
        Library library = new Library();
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum");
        Book b3 = new Book(103, "C Programming", "Dennis Ritchie");
        Member m1 = new Member(1, "Arun");
        Member m2 = new Member(2, "Ravi");
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addMember(m1);
        library.addMember(m2);
        library.displayBooks();
        System.out.println("\n--- Borrow Book ---");
        library.borrowBook(101, 1);
        library.borrowBook(101, 2);
        System.out.println("\n--- Return Book ---");
        library.returnBook(101);
        library.displayBooks();
    }
}

