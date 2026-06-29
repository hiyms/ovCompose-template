package com.tencent.compose

internal interface Platform {
    val name: String
}

internal expect fun getPlatform(): Platform
