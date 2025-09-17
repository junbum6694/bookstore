package est.bookstore.dto;

import est.bookstore.domain.Book;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddBookRequest {
  private String isbn;
  private String title;
  private String author;
  private int price;

  public AddBookRequest(String isbn, String title, String author, int price) {
    this.isbn = isbn;
    this.title = title;
    this.author = author;
    this.price = price;
  }

  public Book toEntity() {
    return new Book(this.isbn, this.title, this.author, this.price);
  }
}
