const searchBtn = document.getElementById('search-btn');

searchBtn.addEventListener('click', function(e) {
  e.preventDefault();

  const search = document.getElementById('search').value;
  if(!search){
    alert('검색어를 입력하세요');
  } else {
    window.location.href = `/api/search/${search}`;
  }
});