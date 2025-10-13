package be.howest.mobilesecurity.bookpedia.book.data.repository

import be.howest.mobilesecurity.bookpedia.book.data.mappers.toBook
import be.howest.mobilesecurity.bookpedia.book.data.network.KtorRemoteBookDataSource
import be.howest.mobilesecurity.bookpedia.book.domain.Book
import be.howest.mobilesecurity.bookpedia.book.domain.BookRepository
import be.howest.mobilesecurity.bookpedia.core.domain.DataError
import be.howest.mobilesecurity.bookpedia.core.domain.Result
import be.howest.mobilesecurity.bookpedia.core.domain.map

class DefaultBookRepository(
    private val remoteBookDataSource: KtorRemoteBookDataSource,
): BookRepository {
    override suspend fun searchBooks(query: String, resultLimit: Int?): Result<List<Book>, DataError.Remote> {
        return remoteBookDataSource
            .searchBooks(query, resultLimit)
            .map { dto ->
                dto.results.map { it.toBook() }
            }
    }

    override suspend fun getBookDescription(bookId: String): Result<String?, DataError> {
        return remoteBookDataSource
            .getBookDetails(bookId)
            .map { it.description }
    }
}
