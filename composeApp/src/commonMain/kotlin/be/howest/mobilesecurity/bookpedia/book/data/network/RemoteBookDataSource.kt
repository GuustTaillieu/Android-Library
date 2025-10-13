package be.howest.mobilesecurity.bookpedia.book.data.network

import be.howest.mobilesecurity.bookpedia.book.data.dto.BookWorkDto
import be.howest.mobilesecurity.bookpedia.book.data.dto.SearchResponseDto
import be.howest.mobilesecurity.bookpedia.core.domain.DataError
import be.howest.mobilesecurity.bookpedia.core.domain.Result

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null,
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookId: String): Result<BookWorkDto, DataError.Remote>
}
