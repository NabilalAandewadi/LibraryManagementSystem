package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class Branch {

    private String name;

    private List<Book> books=new ArrayList<>();


    public Branch(String name) {
        this.name = name;
    }


    public String getName() {
        return name;
    }

    public List<Book> getBooks() {
        return books;
    }
}
