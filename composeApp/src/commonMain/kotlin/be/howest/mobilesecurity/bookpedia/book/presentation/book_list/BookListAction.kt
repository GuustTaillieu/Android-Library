package be.howest.mobilesecurity.bookpedia.book.presentation.book_list

import be.howest.mobilesecurity.bookpedia.book.domain.Book

sealed interface BookListAction {
  data class OnSearchQueryChange(val searchQuery: String) : BookListAction
  data class OnBookClick(val book: Book) : BookListAction
  data class OnTabSelected(val selectedTabIndex: Int) : BookListAction
}
