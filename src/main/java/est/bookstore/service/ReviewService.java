package est.bookstore.service;

import est.bookstore.domain.Book;
import est.bookstore.domain.Review;
import est.bookstore.dto.AddReviewRequest;
import est.bookstore.repository.BookRepository;
import est.bookstore.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
  private final ReviewRepository reviewRepository;
  private final BookRepository bookRepository;

  @Autowired
  public ReviewService(ReviewRepository reviewRepository,  BookRepository bookRepository) {
    this.reviewRepository = reviewRepository;
    this.bookRepository = bookRepository;
  }

  public Review saveReview(AddReviewRequest request) {
    Book book = bookRepository.findById(request.getBook()).orElse(null);
    return reviewRepository.save(request.toEntity(book));
  }

  public Review updateReview(AddReviewRequest request) {
    Review review = reviewRepository.findById(request.getId())
                            .orElse(null);
    review.setContent(request.getContent());
    review.setRating(request.getRating());

    return reviewRepository.save(review);
  }

  public void deleteReview(int id) {
    reviewRepository.deleteById(id);
  }
}
