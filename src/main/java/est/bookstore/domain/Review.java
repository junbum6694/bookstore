package est.bookstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "reviews")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Review {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "book_isbn", nullable = false)
  private Book book;

  @Column(nullable = false)
  private String content;

  @Column(nullable = false)
  private int rating;

  public Review(Book book, String content, int rating) {
    this.book = book;
    this.content = content;
    this.rating = rating;
  }
}