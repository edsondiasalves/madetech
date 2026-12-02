package com.gymreviewer.app.screens

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.LocaleList
import android.util.Log
import androidx.test.platform.app.InstrumentationRegistry
import java.io.File
import java.io.FileOutputStream
import java.util.Locale

/**
 * Captures full-screen UI-test screenshots and stores them under
 * /sdcard/tests/<language>/<name>.png so they can be pulled by the
 * MadeTech screenshot script.
 *
 * The language is supplied with:
 *   -e screenshotLanguage pt-PT|pt-BR|en
 */
object SiteScreenshotCapture {

    val language: String
        get() = InstrumentationRegistry.getArguments()
            .getString("screenshotLanguage")
            ?.takeIf { it.isNotBlank() }
            ?: "pt-PT"

    fun wakeDevice() {
        val uiAutomation = InstrumentationRegistry.getInstrumentation().uiAutomation ?: return
        uiAutomation.executeShellCommand("input keyevent KEYCODE_WAKEUP").close()
        uiAutomation.executeShellCommand("wm dismiss-keyguard").close()
        uiAutomation.executeShellCommand("cmd statusbar collapse").close()
        Thread.sleep(500)
    }

    fun applyLanguage() {
        wakeDevice()
        val tag = when (language) {
            "en" -> "en"
            "pt-BR" -> "pt-BR"
            else -> "pt-PT"
        }
        val locale = Locale.forLanguageTag(tag)
        Locale.setDefault(locale)
        LocaleList.setDefault(LocaleList(locale))
    }

    fun capture(name: String) {
        wakeDevice()
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val uiAutomation = instrumentation.uiAutomation ?: return
        val directory = "/sdcard/tests/$language"
        uiAutomation.executeShellCommand("mkdir -p $directory").close()
        uiAutomation.executeShellCommand("chmod 777 $directory").close()

        val screenshot = uiAutomation.takeScreenshot() ?: return
        val resources = instrumentation.targetContext.resources
        val statusBarHeight = dimension(resources, "status_bar_height")
        val navigationBarHeight = dimension(resources, "navigation_bar_height")
        val croppedHeight = (screenshot.height - statusBarHeight - navigationBarHeight).coerceAtLeast(1)
        val cropped = Bitmap.createBitmap(screenshot, 0, statusBarHeight, screenshot.width, croppedHeight)

        // Mask the very top row to ensure the status bar never leaks into the image.
        val bitmap = cropped.copy(Bitmap.Config.ARGB_8888, true)
        Canvas(bitmap).drawRect(
            0f,
            0f,
            bitmap.width.toFloat(),
            1f,
            Paint().apply { color = Color.BLACK }
        )

        val privateFile = File(
            instrumentation.targetContext.getExternalFilesDir(null),
            "site-$name.png"
        )
        FileOutputStream(privateFile).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        uiAutomation.executeShellCommand("cp ${privateFile.absolutePath} $directory/$name.png").close()

        bitmap.recycle()
        cropped.recycle()
        screenshot.recycle()
        Log.d("SiteScreenshotCapture", "Wrote $directory/$name.png (${language})")
    }

    private fun dimension(resources: android.content.res.Resources, name: String): Int {
        val id = resources.getIdentifier(name, "dimen", "android")
        return if (id > 0) resources.getDimensionPixelSize(id) else 0
    }
}
