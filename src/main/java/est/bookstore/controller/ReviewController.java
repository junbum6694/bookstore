package est.bookstore.controller;

import est.bookstore.domain.Review;
import est.bookstore.dto.AddReviewRequest;
import est.bookstore.repository.ReviewRepository;
import est.bookstore.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class ReviewController {
  private final ReviewService reviewService;

  @Autowired
  public ReviewController(ReviewService reviewService) {
    this.reviewService = reviewService;
  }

  @PostMapping("/api/reviews")
  @ResponseBody
  public Review addReview(@RequestBody AddReviewRequest request) {
    return reviewService.saveReview(request);
  }

  @PutMapping("/api/reviews")
  public ResponseEntity<Void> updateReview(@RequestBody AddReviewRequest request) {
    reviewService.updateReview(request);
    return ResponseEntity.ok().build();
  }

  @DeleteMapping("/api/reviews/{id}")
  public ResponseEntity<Void> deleteReview(@PathVariable int id) {
    reviewService.deleteReview(id);
    return ResponseEntity.ok().build();
  }
}
