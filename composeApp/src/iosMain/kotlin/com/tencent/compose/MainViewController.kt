@file:Suppress("unused")

package com.tencent.compose

import androidx.compose.ui.window.ComposeUIViewController
import kotlin.experimental.ExperimentalObjCName

@OptIn(ExperimentalObjCName::class)
@ObjCName("MainViewController")
fun MainViewController() = ComposeUIViewController {
    App()
}
