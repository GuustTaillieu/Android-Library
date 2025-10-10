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

@Composable
@Preview
fun App(
    engine: HttpClientEngine
) {
    MaterialTheme {
        BookListScreenRoot(
            viewModel = remember { BookListViewModel(
                dataSource = DefaultBookRepository(
                    remoteBookDataSource = KtorRemoteBookDataSource(
                        httpClient = HttpClientFactory.create(
                            engine = engine
                        )
                    )
                )
            ) },
            onBookClick = {}
        )
    }
}
