package est.bookstore.dto;

import est.bookstore.domain.Book;
import est.bookstore.domain.Review;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddReviewRequest {
  private int id;
  private String book;
  private String content;
  private int rating;

  public AddReviewRequest(int id, String book, String content, int rating) {
    this.id = id;
    this.book = book;
    this.content = content;
    this.rating = rating;
  }

  public Review toEntity(Book book) {
    return new Review(book, this.content, this.rating);
  }
}
