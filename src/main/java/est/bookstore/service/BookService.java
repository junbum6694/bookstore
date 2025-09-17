package est.bookstore.service;

import est.bookstore.domain.Book;
import est.bookstore.dto.AddBookRequest;
import est.bookstore.repository.BookRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookService {
  private final BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public List<Book> findAllBooks() {
    return bookRepository.findAll();
  }

  public List<Book> findBooksByTitle(String title) {
    return bookRepository.findByTitleContains(title);
  }

  public Book findBookByIsbn(String isbn) {
    Book book = bookRepository.findById(isbn)
                   .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book with ID " + isbn + " not found"));
    book.getReviews().size();
    return book;
  }

  public Book saveBook(AddBookRequest request) {
    Book book = request.toEntity();
    return bookRepository.save(book);
  }

  public Book updateBook(AddBookRequest request) {
    Book book = request.toEntity();
    return bookRepository.save(book);
  }

  public void deleteBook(String isbn) {
    bookRepository.deleteById(isbn);
  }
}
