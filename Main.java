import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        library.addUser(new User("Alice",101));
        library.addUser(new User("Ankit", 102));

        library.addBook(new Book("Harry Potter", "J.K Rowlings"));
        library.addBook(new Book("Geetanjali", "Rabindranath Tagore"));

        System.out.println("WELCOME TO LIBRARY MANAGEMENT APP");
        int option;
        do {
            System.out.println("PRESS 1 TO VIEW BOOKS");
            System.out.println("PRESS 2 TO ISSUE BOOK");
            System.out.println("PRESS 3 TO RETURN BOOK");
            System.out.println("PRESS 4 TO EXIT....");
            System.out.print("Enter your option: ");
            option = sc.nextInt();
            System.out.println();
            switch(option) {
                case 1: library.viewBooks();
                        System.out.println("---------------------------------");
                        break;
                case 2: sc.nextLine();
                        System.out.print("Enter the title of Book: ");
                        String title = sc.nextLine();
                        System.out.print("Enter UserId: ");
                        int userId = sc.nextInt();
                        library.issueBook(title, userId);
                        System.out.println("---------------------------------");
                        break;
                case 3: sc.nextLine();
                        System.out.print("Enter the title of book to return: ");
                        String bookTitle = sc.nextLine();
                        library.returnBook(bookTitle);
                        System.out.println("---------------------------------");
                        break;
                case 4: System.out.println("Thank You for Using Our App");
                        System.out.println("Exiting the System");
                        return;
                default: System.out.println("Invalid option Enter a valid Option(1-4): ");
            }

        } while(option != 4);

        sc.close();
    }
    
}
