package be.howest.mobilesecurity

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform