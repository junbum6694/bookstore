package est.bookstore.controller;

import est.bookstore.domain.Book;
import est.bookstore.dto.AddBookRequest;
import est.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

  @Controller
  public class BookController {
    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
      this.bookService = bookService;
    }

    @GetMapping("/books")
    public String getBooks(Model model) {
      List<Book> bookList = bookService.findAllBooks();
      model.addAttribute("bookList", bookList);
      return "bookManage";
    }

    @GetMapping("/api/search/{title}")
    public String getBooksByTitle(@PathVariable String title, Model model) {
      List<Book> bookList = bookService.findBooksByTitle(title);
      model.addAttribute("search", title);
      model.addAttribute("bookList", bookList);
      return "bookManage";
    }

    @GetMapping("/books/{isbn}")
    public String getBookDetail(@PathVariable String isbn, Model model) {
      Book book = bookService.findBookByIsbn(isbn);
      model.addAttribute("book", book);
      return "bookDetail";
    }

    @PostMapping("/books")
    public String addBook(@ModelAttribute AddBookRequest request) {
      bookService.saveBook(request);
      return "redirect:/books";
    }

    @PutMapping("/api/books")
    public String updateBook(@RequestBody AddBookRequest request) {
      bookService.updateBook(request);
      return "redirect:/books";
    }

    @DeleteMapping("/api/books/{isbn}")
    public ResponseEntity<Void> deleteBook(@PathVariable String isbn) {
      bookService.deleteBook(isbn);
      return ResponseEntity.ok().build();
    }

  }
