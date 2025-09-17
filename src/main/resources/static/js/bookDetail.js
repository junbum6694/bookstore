const updateform = document.getElementById('bookUpdateForm');

function submitForm() {
  const formData = new FormData(updateform);
  const data = Object.fromEntries(formData.entries());

  fetch('/api/books', {
    method: 'PUT',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(data)
  }).then(response => {
    if(response.ok) {
      alert('수정 완료');
      location.reload();
    }
  });
}

const deleteBtn = document.getElementById('delete-btn');
const isbn = deleteBtn.dataset.isbn;

deleteBtn.addEventListener('click', function(e) {
  e.preventDefault();

  fetch(`/api/books/${isbn}`, {
    method: 'DELETE'
  }).then(response => {
    if (response.ok) {
      alert('삭제 완료');
      window.location.href = '/books';
    }
  });
})

// 리뷰

const reviewform = document.getElementById('review-form');
const riviewBtn = document.getElementById('review-btn');

riviewBtn.addEventListener('click', function(e) {
  e.preventDefault();

  const formData = new FormData(reviewform);
  const data = Object.fromEntries(formData.entries());

  data.rating = Number(data.rating);

  fetch('/api/reviews', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(data)
  }).then(response => {
    if(response.ok) {
      alert('등록 완료');
      location.reload();
    }
  });
});

const reviewsContainer = document.getElementById('reviews-container');

reviewsContainer.addEventListener('click', function(e) {
  const target = e.target;

  // 수정
  if(target.classList.contains('review-update-btn')) {
    e.preventDefault();
    const form = target.closest('form');
    const content = form.querySelector('.review-content').value;
    const rating = Number(form.querySelector('.review-rating').value);
    const id = target.dataset.id;

    fetch('/api/reviews', {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ id, content, rating })
    }).then(res => {
      if(res.ok) {
        alert('수정 완료');
        location.reload();
      }
    });
  }

  // 삭제
  if(target.classList.contains('review-delete-btn')) {
    e.preventDefault();
    const id = target.dataset.id;
    if(!confirm('정말 삭제하시겠습니까?')) return;

    fetch(`/api/reviews/${id}`, { method: 'DELETE' })
        .then(res => {
          if(res.ok) {
            alert('삭제 완료');
            location.reload();
          }
        });
  }
});
