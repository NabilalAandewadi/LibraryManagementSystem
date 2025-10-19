package LibraryManagement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/*
@Author
Nabilal Aandewadi
Library Management System
*/

public class Patron implements UserObserver {


   private static final Logger log=Logger.getLogger(Patron.class.getName());

   /*Instance varieables*/
    private String name;
    private String id;
    private Map<Book, LocalDate> currentBorrowed= new HashMap<>();
    private List<BorrowedData> auditHistory=new ArrayList<>();
/*constructor for name and id*/
    public Patron(String name, String id) {
        this.name = name;
        this.id = id;
    }

    //*Implements UserObserver method*/
    @Override
    public void update(Book book) {
     log.info("PATRON"+name+"has been Informed That book"+book.getTitle()+"now available");
    }
/* for getters of instance variable*/
    public List<BorrowedData> getAuditHistory() {
        return auditHistory;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public Map<Book, LocalDate> getCurrentBorrowed() {
        return currentBorrowed;
    }
/*Setter for required  variable*/
    public void setName(String name) {
        this.name = name;
    }

    public boolean hasBorrowed(Book book){

        boolean InAudit=auditHistory.stream().anyMatch(data->data.getBook().equals(book));
        return InAudit||currentBorrowed.containsKey(book);

    }
}
