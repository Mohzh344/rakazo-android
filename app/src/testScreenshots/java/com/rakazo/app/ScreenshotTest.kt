package com.rakazo.app

import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.rakazo.app.ui.ScreenshotGalleryChat
import com.rakazo.app.ui.ScreenshotGalleryHome
import org.junit.Rule
import org.junit.Test

class ScreenshotTest {
    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_7,
        theme = "android:Theme.Material.NoActionBar.Fullscreen",
        showSystemUi = false,
    )

    @Test
    fun home() {
        paparazzi.snapshot { ScreenshotGalleryHome() }
    }

    @Test
    fun chat() {
        paparazzi.snapshot { ScreenshotGalleryChat() }
    }
}
