package space.xxhui

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform