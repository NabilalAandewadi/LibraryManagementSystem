package LibraryManagement;

import java.time.LocalDate;

/*
@Author
Nabilal Aandewadi
Library Management System
*/
public class BorrowedData {
    

    private Book book;

    private LocalDate borrowDate;
    private LocalDate returnDate;

    public BorrowedData(Book book, LocalDate borrowDate, LocalDate returnDate) {
        this.book = book;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
