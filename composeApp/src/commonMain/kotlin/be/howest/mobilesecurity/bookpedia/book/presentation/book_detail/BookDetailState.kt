package be.howest.mobilesecurity.bookpedia.book.presentation.book_detail

import be.howest.mobilesecurity.bookpedia.book.domain.Book

data class BookDetailState(
  val isLoading: Boolean = true,
  val isFavorite: Boolean = true,
  val book: Book? = null,
)
