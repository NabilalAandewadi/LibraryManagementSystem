import LibraryManagement.*;

import java.util.List;
import java.util.logging.Logger;

/*
@Author
Nabilal Aandewadi
Library Management System
*/
public class Main {

    /* using logger insted of sysout*/
    public static void main(String[] args) {

//        System.out.println("Hello, World!");
Logger log= Logger.getLogger(Main.class.getName());
        Library library = Library.getInstance();

        // 1. Add branches
        library.addBranch("Mumbai");
        library.addBranch("Banglore");
        log.info("Initialized branches.");

        // 2. Add books to branches
        Book book1 = new Book("The Success Story", "APJ abdul Kalam", "APJ-2000", 2000);
        Book book2 = new Book("Struggling  Story", "Nabil", "Nabil-2010", 2010);
        Book book3 = new Book("Good teacher", "Pawan", "Pawan-2025", 2025);
        Book book4 = new Book("Peace", "unknown", "Unk-2000", 2000);

        library.addBook(book1, "Mumbai");
        library.addBook(book2, "Mumbai");
        library.addBook(book3, "Banglore");
        library.addBook(book4, "Banglore");
        log.info("Added books to branches.");

        // 3. Add patrons
        Patron patron1 = new Patron("Nabilal", "P001");
        Patron patron2 = new Patron("Pawan", "P002");
        library.addPatron(patron1);
        library.addPatron(patron2);
        log.info("Added patrons.");

        // 4. Update book and patron information
        library.updateBook(book1, "The Great Missile Man", " APJ Abdul Kalam", 2001);
        library.updatePatron(patron1, "Nabilal");
        log.info("Updated book and patron information.");

        // 5. Search books
        log.info("Searching books by title 'The Great Missile Man':");
        List<Book> titleResults = library.findBooks("The Great Missile Man", new TitleFilter());
        for (Book book : titleResults) {
            log.info("Found book: " + book.getTitle() + " by " + book.getAuthor());
        }

        log.info("Searching books by author 'APJ Abdul Kalam':");
        List<Book> authorResults = library.findBooks("v", new AuthorFilter());
        for (Book book : authorResults) {
            log.info("Found book: " + book.getTitle() + " by " + book.getAuthor());
        }

        log.info("Searching books by ISBN 'APJ-2001':");
        List<Book> isbnResults = library.findBooks("APJ-2001", new IsbnFilter());
        for (Book book : isbnResults) {
            log.info("Found book: " + book.getTitle() + " by " + book.getAuthor());
        }

        // 6. Checkout and return books
        library.checkOut(book1, patron1);
        library.checkOut(book2, patron1);
        log.info("Patron Nabilal checked out books.");

        library.returnBook(book1, patron1);
        log.info("Patron Nabilal returned 'The Great Missile Man'.");

        // 7. Reserve a book
        library.checkOut(book3, patron1); // Borrow book3 to make it unavailable
        library.reserveBook(book3, patron2);
        log.info("Patron Pawan reserved 'Good teacher'.");
        library.returnBook(book3, patron1); // Return triggers notification to Bob
        log.info("Returned 'Good teacher', should notify Pawan.");

        // 8. Transfer a book mumbai to banglore
        library.transferBook(book2, "Mumbai", "Banglore");
        log.info("Transferred 'Struggling Story' from Mumbai to Banglore.");

        // 9. Generate recommendations for a patron
        log.info("Generating recommendations for Nabilal:");
        List<Book> recommendations = library.getRecommendations(patron1);
        for (Book book : recommendations) {
            log.info("Recommended book: " + book.getTitle() + " by " + book.getAuthor());
        }
    }




}