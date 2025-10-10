package be.howest.mobilesecurity.bookpedia.book.presentation.book_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import be.howest.mobilesecurity.bookpedia.book.domain.Book
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.components.BookList
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.components.BookSearchBar
import be.howest.mobilesecurity.bookpedia.core.presentation.DarkBlue
import be.howest.mobilesecurity.bookpedia.core.presentation.DesertWhite
import be.howest.mobilesecurity.bookpedia.core.presentation.SandYellow
import library.composeapp.generated.resources.Res
import library.composeapp.generated.resources.favorites
import library.composeapp.generated.resources.no_favorite_results
import library.composeapp.generated.resources.no_results
import library.composeapp.generated.resources.search_results
import org.jetbrains.compose.resources.stringResource

@Composable
fun BookListScreenRoot(
  viewModel: BookListViewModel = koinViewModel(),
  onBookClick: (Book) -> Unit,
  modifier: Modifier = Modifier,
) {
  val state by viewModel.state.collectAsStateWithLifecycle()

  BookListScreen(
    state = state,
    onAction = { action ->
      when (action) {
        is BookListAction.OnBookClick -> onBookClick(action.book)
        else -> Unit
      }

      viewModel.onAction(action)
    }
  )
}

@Composable
fun BookListScreen(
  state: BookListState,
  onAction: (BookListAction) -> Unit,
) {
  val keyboardController = LocalSoftwareKeyboardController.current
  val pagerState = rememberPagerState { 2 }
  val searchResultsListState = rememberLazyListState()
  val favoritesListState = rememberLazyListState()

  LaunchedEffect(state.searchResults) {
    searchResultsListState.animateScrollToItem(0)
  }

  LaunchedEffect(state.selectedTabIndex) {
    pagerState.animateScrollToPage(state.selectedTabIndex)
  }

  LaunchedEffect(pagerState.currentPage) {
    onAction(BookListAction.OnTabSelected(pagerState.currentPage))
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(DarkBlue)
      .statusBarsPadding(),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    BookSearchBar(
      searchQuery = state.searchQuery,
      onSearchQueryChange = {
        onAction(BookListAction.OnSearchQueryChange(it))
      },
      onImeSearch = {
        keyboardController?.hide()
      },
      modifier = Modifier
        .widthIn(max = 400.dp)
        .fillMaxWidth()
        .padding(16.dp)
    )
    Surface(
      shape = RoundedCornerShape(20.dp, 20.dp, 0.dp, 0.dp),
      color = DesertWhite,
      modifier = Modifier
        .fillMaxSize(),
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        TabRow(
          selectedTabIndex = state.selectedTabIndex,
          modifier = Modifier
            .padding(vertical = 12.dp)
            .widthIn(max = 700.dp)
            .fillMaxWidth(),
          indicator = { tabPositions ->
              TabRowDefaults.SecondaryIndicator(
                  color = SandYellow,
                  modifier = Modifier
                    .tabIndicatorOffset(tabPositions[state.selectedTabIndex])
              )
          },
          containerColor = DesertWhite,
        ) {
          Tab(
            selected = state.selectedTabIndex == 0,
            onClick = {
              onAction(BookListAction.OnTabSelected(0))
            },
            modifier = Modifier
              .weight(1f),
            selectedContentColor = SandYellow,
            unselectedContentColor = Color.Black.copy(alpha = 0.5f)
          ) {
            Text(
              text = stringResource(Res.string.search_results),
                modifier = Modifier
                  .padding(vertical = 8.dp)
            )
          }
          Tab(
            selected = state.selectedTabIndex == 1,
            onClick = {
              onAction(BookListAction.OnTabSelected(1))
            },
            modifier = Modifier
              .weight(1f),
            selectedContentColor = SandYellow,
            unselectedContentColor = Color.Black.copy(alpha = 0.5f)
          ) {
            Text(
              text = stringResource(Res.string.favorites),
              modifier = Modifier
                .padding(vertical = 8.dp)
            )
          }
        }
        Spacer(
            modifier = Modifier
              .height(4.dp)
        )
        HorizontalPager(
          state = pagerState,
          modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        ) { pagerIndex ->
          Box(
            modifier = Modifier
              .fillMaxSize(),
            contentAlignment = Alignment.Center,
          ) {
            when (pagerIndex) {
              0 -> {
                if (state.isLoading) {
                  CircularProgressIndicator()
                } else {
                  when {
                    state.errorMessage != null -> {
                      Text(
                        text = state.errorMessage.toString(),
                        textAlign = TextAlign.Center,
                      )
                    }
                    state.searchResults.isEmpty() -> {
                      Text(
                        text = stringResource(Res.string.no_results),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.error,
                      )
                    }
                    else -> {
                      BookList(
                        books = state.searchResults,
                        onBookClick = {
                          onAction(BookListAction.OnBookClick(it))
                        },
                        scrollState = searchResultsListState,
                        modifier = Modifier
                          .fillMaxSize()
                          .padding(16.dp),
                      )
                    }
                  }
                }
              }
              1 -> {
                if (state.favoriteBooks.isEmpty()) {
                  Text(
                    text = stringResource(Res.string.no_favorite_results),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.error,
                  )
                } else {
                  BookList(
                    books = state.favoriteBooks,
                    onBookClick = {
                      onAction(BookListAction.OnBookClick(it))
                    },
                    scrollState = favoritesListState,
                    modifier = Modifier
                      .fillMaxSize()
                      .padding(16.dp),
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}
