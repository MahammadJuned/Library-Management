import java.util.List;
import java.util.ArrayList;
public class Library {
    List<User> users = new ArrayList<>();
    List<Book> books = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void viewBooks() {
        System.out.println("Available Books: ");
        for(Book book: books) {
            System.out.println(book);
        }
    }

    public void issueBook(String title, int userId) {
        Book bookToIssue = null;
        for(Book book: books) {
            if(book.getTitle().trim().equalsIgnoreCase(title.trim())) {
                bookToIssue = book;
                break;
            }
        }
        if(bookToIssue == null) {
            System.out.println("No Book found with title: " + title);
        } else if(bookToIssue.isIssued()) {
            System.out.println("Book is already issued...");
        } else {
            bookToIssue.issued();
            System.out.println("Book is issued to userId: " + userId);
        }
    }

    public void returnBook(String title) {
        for(Book book: books) {
            if(book.getTitle().equalsIgnoreCase(title)) {
                if(book.isIssued()) {
                book.returnBook();
                System.out.println("Book is returned successfully...");
                } else {
                    System.out.println("Book was not issued...");
                }
                return;
            }
        }
        System.out.println("Book not found....");
    }
    
}
