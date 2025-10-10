package be.howest.mobilesecurity

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import be.howest.mobilesecurity.bookpedia.book.domain.Book
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.BookListScreen
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.BookListState
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.components.BookSearchBar

@Preview(showBackground = true)
@Composable
fun BookSearchBarPreview() {
  MaterialTheme {
    Box (
      modifier = Modifier.fillMaxSize()
    ) {
      BookSearchBar(
        searchQuery = "Kotlin",
        onSearchQueryChange = {},
        onImeSearch = {},
        modifier = Modifier
          .fillMaxWidth()
      )
    }
  }
}

private val books = (1 .. 100 ).map {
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

@Preview(showBackground = true)
@Composable
fun BookListScreenPreview() {
  BookListScreen(
    state = BookListState(
      searchResults = books,
    ),
    onAction = {},
  )
}
