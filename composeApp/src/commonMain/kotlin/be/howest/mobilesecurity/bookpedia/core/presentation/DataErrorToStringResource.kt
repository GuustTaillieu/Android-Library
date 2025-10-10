package be.howest.mobilesecurity.bookpedia.core.presentation

import be.howest.mobilesecurity.bookpedia.core.domain.DataError
import library.composeapp.generated.resources.Res
import library.composeapp.generated.resources.data_error_disk_full
import library.composeapp.generated.resources.data_error_no_internet
import library.composeapp.generated.resources.data_error_request_timeout
import library.composeapp.generated.resources.data_error_serialization
import library.composeapp.generated.resources.data_error_server
import library.composeapp.generated.resources.data_error_too_many_requests
import library.composeapp.generated.resources.data_error_unknown

fun DataError.toUiText(): UiText {
    val stringRes = when(this) {
        DataError.Local.DISK_FULL -> Res.string.data_error_disk_full
        DataError.Local.UNKNOWN -> Res.string.data_error_unknown
        DataError.Remote.SERIALIZATION -> Res.string.data_error_serialization
        DataError.Remote.REQUEST_TIMEOUT -> Res.string.data_error_request_timeout
        DataError.Remote.TOO_MANY_REQUESTS -> Res.string.data_error_too_many_requests
        DataError.Remote.NO_INTERNET -> Res.string.data_error_no_internet
        DataError.Remote.SERVER -> Res.string.data_error_server
        DataError.Remote.UNKNOWN -> Res.string.data_error_unknown
    }

    return UiText.StringResourceId(stringRes)
}
