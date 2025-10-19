package LibraryManagement;

import java.util.List;
import java.util.stream.Collectors;

public class AuthorFilter implements FilterStatergy{
    @Override
    public List<Book> search(List<Book> books, String searchKey) {
        String upperTosearchkey=searchKey.toUpperCase();

        return books.stream().filter(book->book.getAuthor().toUpperCase().contains(upperTosearchkey))
                .collect(Collectors.toList());
    }
}
