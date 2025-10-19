package LibraryManagement;

import java.util.List;

public interface FilterStatergy {


    List<Book> search(List<Book> books,String searchKey);
}
