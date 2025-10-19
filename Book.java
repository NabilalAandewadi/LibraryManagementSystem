package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

/*
@Author
Nabilal Aandewadi
Library Management System
*/

public class Book implements TrailOfObservable {


    private String title;
    private String author;
    private String isbn;
    private int publishYear;
    private boolean isAvailable=true;
    private Patron borrowedBy;
    private List<UserObserver> observers=new ArrayList<>();

    public Book(String title, String author, String isbn, int publishYear) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publishYear = publishYear;
    }


    @Override
    public void addUserObserver(UserObserver userObserver) {
        observers.add(userObserver);
    }

    @Override
    public void removeUserObser(UserObserver userObserver) {

        observers.remove(userObserver);
    }

    @Override
    public void informObservers() {

        for(UserObserver userObserver:observers){
            userObserver.update(this);

        }
    }

/*Getter of Book Class*/
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIsbn() {
        return isbn;
    }


    public Patron getBorrowedBy() {
        return borrowedBy;
    }

    /*Setter Of Book class*/

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }


    public void setBorrowedBy(Patron borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }
}
