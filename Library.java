package LibraryManagement;

import java.time.LocalDate;
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/*
@Author
Nabilal Aandewadi
Library Management System
*/

public class Library {

    public static Logger log=Logger.getLogger(Library.class.getName());

    public  static  Library instance=null;

    private Map<String,Branch> branches=new HashMap<>();

    private List<Patron> patrons=new ArrayList<>();

    private Library(){

    }

    public static synchronized Library getInstance(){
        if(instance==null){
            instance=new Library();
        }
        return instance;
    }

    /* Add Branch*/
    public void addBranch(String branchName){
        if(!branches.containsKey(branchName)){
            branches.put(branchName,new Branch(branchName));
        }else{
            log.info("branch is already exist");
        }
    }

    /* Add Book*/
    public void addBook(Book book,String branchName){
        Branch branch=branches.get(branchName);

        if(branch!=null){
            branch.getBooks().add(book);
            log.info("book has succesfully added "+" "+book.getTitle()+"in branch"+" "+branchName);
        }else{
            log.info("branch name is not present");
        }
    }

    /*removed Book from branche*/
    public void removedBook(Book book,String branchName){
        Branch branch=branches.get(branchName);
        if(branch!=null && branch.getBooks().remove(book)){
            log.info("Removed book"+book.getTitle()+"from branch"+branchName);
        }else
        {
            log.info("Sorry cant removed thos book"+book.getTitle()+"from"+branchName);

        }


    }

    /* Update Books*/

    public void updateBook(Book book,String newtitle,String newAuthor,int newYear){

        book.setAuthor(newAuthor);
        book.setTitle(newtitle);
        book.setPublishYear(newYear);
        log.info("book has been successfully updated");
    }

    public List<Book> getAllBooks()
    {
        return branches.values().stream()
                .flatMap(branch -> branch.getBooks().stream())
                .collect(Collectors.toList());
    }

    /*Find allBooks*/
    public List<Book> findBooks(String searchKey,FilterStatergy statergy){
        List<Book> allBooks=getAllBooks();
        return statergy.search(allBooks,searchKey);
    }
/*Add Patron*/
    public void addPatron(Patron patron){
        patrons.add(patron);
        log.info ("patron has been added"+" "+patron.getName());
    }


    /*Update Patron*/
    public void updatePatron(Patron patron, String newName){
        patron.setName(newName);
        log.info("Update Patron"+" "+newName);
    }

    /*Lending Process book checkout*/

    public void checkOut(Book book,Patron patron){

        if(book.isAvailable()){
            book.setAvailable(false);
            book.setBorrowedBy(patron);
            patron.getCurrentBorrowed().put(book, LocalDate.now());

            log.info("Book '"+" " + book.getTitle() + "' checked out by " +" "+ patron.getName());
        } else {
            log.warning("Book '" + book.getTitle() + "' is not available.");
        }
    }

    /*Returning Book*/
    public void returnBook(Book book, Patron patron) {
        if (book.getBorrowedBy() != null && book.getBorrowedBy().equals(patron)) {
            book.setAvailable(true);
            book.setBorrowedBy(null);
            LocalDate borrowDate = patron.getCurrentBorrowed().remove(book);
            if (borrowDate != null) {
                patron.getAuditHistory().add(new BorrowedData(book, borrowDate, LocalDate.now()));
                log.info("Book '" + book.getTitle() + "' returned by " + patron.getName());
            }
            book.informObservers();
        } else {
            log.warning("Cannot return book '" + book.getTitle() + "' by this patron.");
        }
    }

    // Reservation System
    public void reserveBook(Book book, Patron patron) {
        if (!book.isAvailable()) {
            book.addUserObserver(patron);
            log.info("Book '" + book.getTitle() + "' reserved by " + patron.getName());
        } else {
            log.info("Book '" + book.getTitle() + "' is available, no need to reserve.");
        }
    }

    // Multi-branch Support: Transfer
    public void transferBook(Book book, String fromBranchName, String toBranchName) {
        if (!book.isAvailable()) {
            log.warning("Cannot transfer borrowed book '" + book.getTitle() + "'.");
            return;
        }
        Branch fromBranch = branches.get(fromBranchName);
        Branch toBranch = branches.get(toBranchName);
        if (fromBranch != null && toBranch != null && fromBranch.getBooks().remove(book)) {
            toBranch.getBooks().add(book);
            log.info("Transferred book '" + book.getTitle() + "' from " + fromBranchName + " to " + toBranchName);
        } else {
            log.warning("Could not transfer book.");
        }
    }

    // Recommendation System
    public List<Book> getRecommendations(Patron patron) {
        Set<String> favoriteAuthors = new HashSet<>();
        for (BorrowedData record : patron.getAuditHistory()) {
            favoriteAuthors.add(record.getBook().getAuthor());
        }
        for (Book book : patron.getCurrentBorrowed().keySet()) {
            favoriteAuthors.add(book.getAuthor());
        }
        List<Book> recommendations = new ArrayList<>();
        for (Book book : getAllBooks()) {
            if (favoriteAuthors.contains(book.getAuthor()) && !patron.hasBorrowed(book)) {
                recommendations.add(book);
            }
        }
        return recommendations;
    }


}
