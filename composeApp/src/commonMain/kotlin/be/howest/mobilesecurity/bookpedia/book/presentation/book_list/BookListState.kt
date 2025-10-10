package be.howest.mobilesecurity.bookpedia.book.presentation.book_list

import be.howest.mobilesecurity.bookpedia.book.domain.Book
import be.howest.mobilesecurity.bookpedia.core.presentation.UiText

data class BookListState(
  val searchQuery: String = "Kotlin",
  val searchResults: List<Book> = books,
  val favoriteBooks: List<Book> = emptyList(),
  val isLoading: Boolean = false,
  val selectedTabIndex: Int = 0,
  val errorMessage: UiText? = null
)

val books = (1 .. 100 ).map {
  Book(
    id = it.toString(),
    title = "Kotlin Programming $it",
    authors = listOf("Author $it"),
    description = null,
    imageUrl = "https://test/200/300",
    languages = emptyList(),
    ratingCount = 5,
    averageRating = 4.5,
    firstPublishedYear = null,
    numPages = 100,
    numEditions = 3,
  )
}
