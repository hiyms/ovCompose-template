package com.tencent.compose

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toKString
import platform.ohos.OH_GetOSFullName

internal class OHOSPlatform : Platform {
    @OptIn(ExperimentalForeignApi::class)
    override val name: String = OH_GetOSFullName()?.toKString().orEmpty()
}

internal actual fun getPlatform(): Platform = OHOSPlatform()
