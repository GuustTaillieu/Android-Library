package be.howest.mobilesecurity.bookpedia.di

import be.howest.mobilesecurity.bookpedia.book.data.network.KtorRemoteBookDataSource
import be.howest.mobilesecurity.bookpedia.book.data.network.RemoteBookDataSource
import be.howest.mobilesecurity.bookpedia.book.data.repository.DefaultBookRepository
import be.howest.mobilesecurity.bookpedia.book.domain.BookRepository
import be.howest.mobilesecurity.bookpedia.book.presentation.SelectedBookViewModel
import be.howest.mobilesecurity.bookpedia.book.presentation.book_detail.BookDetailViewModel
import be.howest.mobilesecurity.bookpedia.book.presentation.book_list.BookListViewModel
import be.howest.mobilesecurity.bookpedia.core.data.HttpClientFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
    singleOf(::DefaultBookRepository).bind<BookRepository>()

    viewModelOf(::BookListViewModel)
    viewModelOf(::SelectedBookViewModel)
    viewModelOf(::BookDetailViewModel)
}
