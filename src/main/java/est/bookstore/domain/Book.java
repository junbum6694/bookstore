package est.bookstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "books")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Book {
  @Id
  @Column(nullable = false, unique = true)
  private String isbn;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false)
  private String author;

  @Column(nullable = false)
  private int price;

  @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Review> reviews;

  public Book(String isbn, String title, String author, int price) {
    this.isbn = isbn;
    this.title = title;
    this.author = author;
    this.price = price;
  }
}
