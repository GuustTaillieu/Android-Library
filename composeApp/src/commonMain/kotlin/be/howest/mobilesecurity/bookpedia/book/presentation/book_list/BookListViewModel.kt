package be.howest.mobilesecurity.bookpedia.book.presentation.book_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import be.howest.mobilesecurity.bookpedia.book.domain.Book
import be.howest.mobilesecurity.bookpedia.book.domain.BookRepository
import be.howest.mobilesecurity.bookpedia.core.domain.onError
import be.howest.mobilesecurity.bookpedia.core.domain.onSuccess
import be.howest.mobilesecurity.bookpedia.core.presentation.toUiText
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookListViewModel(
  private val dataSource: BookRepository
): ViewModel() {
  private val _state = MutableStateFlow(BookListState())
  val state = _state
    .onStart {
        if (cachedBooks.isEmpty()) {
          observeSearchQuery()
        }
    }
    .stateIn(
      viewModelScope,
      SharingStarted.WhileSubscribed(5000L),
      _state.value,
    )

  private var cachedBooks = emptyList<Book>()
  private var searchJob: Job? = null

  fun onAction(action: BookListAction) {
    when (action) {
      is BookListAction.OnBookClick -> {

      }
      is BookListAction.OnSearchQueryChange -> {
        _state.update {
          it.copy(searchQuery = action.searchQuery)
        }
      }
      is BookListAction.OnTabSelected -> {
        _state.update {
          it.copy(selectedTabIndex = action.selectedTabIndex)
        }
      }
    }
  }

  private fun observeSearchQuery() {
    state
      .map { it.searchQuery }
      .distinctUntilChanged()
      .debounce(500L)
      .onEach { query ->
        when {
          query.isBlank() -> {
            _state.update { it.copy(
              errorMessage = null,
              searchResults = cachedBooks
            ) }
          }
          query.length >= 2 -> {
            searchJob?.cancel()
            searchJob = searchBooks(query)
          }
        }
      }
      .launchIn(viewModelScope)
  }

  private fun searchBooks(query: String) = viewModelScope.launch {
    _state.update { it.copy(
      isLoading = true,
    ) }
    dataSource
      .searchBooks(query)
      .onSuccess { books ->
        _state.update { it.copy(
          isLoading = false,
          errorMessage = null,
          searchResults = books,
        ) }
      }
      .onError { err ->
        _state.update { it.copy(
          isLoading = false,
          errorMessage = err.toUiText(),
          searchResults = emptyList(),
        ) }
      }
  }
}
