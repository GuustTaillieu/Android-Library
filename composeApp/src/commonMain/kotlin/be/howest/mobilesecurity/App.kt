package be.howest.mobilesecurity

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import be.howest.mobilesecurity.bookpedia.book.data.network.KtorRemoteBookDataSource
import be.howest.mobilesecurity.bookpedia.book.data.repository.DefaultBookRepository
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.BookListScreenRoot
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.BookListViewModel
import be.howest.mobilesecurity.bookpedia.core.data.HttpClientFactory
import io.ktor.client.engine.HttpClientEngine
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App(
) {
    val viewModel = koinViewModel<BookListViewModel>()

    MaterialTheme {
        BookListScreenRoot(
            viewModel = viewModel,
            onBookClick = {}
        )
    }
}
