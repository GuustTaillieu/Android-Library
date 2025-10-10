package be.howest.mobilesecurity.bookpedia.book.data.mappers

import be.howest.mobilesecurity.bookpedia.book.data.dto.SearchedBookDto
import be.howest.mobilesecurity.bookpedia.book.domain.Book

fun SearchedBookDto.toBook(): Book =
    Book(
        id = id.substringAfter("/works/"),
        title = title,
        imageUrl = if (coverKey != null) {
          "https://covers.openlibrary.org/b/olid/${coverKey}-L.jpg"
        } else {
          "https://covers.openlibrary.org/b/id/${coverAlternativeKey}-L.jpg"
        },
        authors = authorNames ?: emptyList(),
        description = null,
        languages = languages ?: emptyList(),
        firstPublishedYear = firstPublishedYear.toString(),
        averageRating = averageRating,
        ratingCount = ratingsCount,
        numEditions = numEditions ?: 0,
        numPages = numPagesMedian ?: 0,
    )
