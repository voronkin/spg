package com.voronkin

import com.microsoft.playwright.Page
import com.microsoft.playwright.Playwright
import com.microsoft.playwright.options.LoadState
import java.nio.file.Files
import java.nio.file.Paths
import kotlin.io.path.nameWithoutExtension

fun main() {
    Playwright.create().use { playwright ->
        val browser = playwright.chromium().launch()
        val page = browser.newPage()

        page.setViewportSize(1920, 1080)

        val rootPath = Paths.get("./my-projects")

        Files.walk(rootPath)
            .filter { it.toString().endsWith(".html") }
            .forEach { htmlFile ->
                val absolutePath = htmlFile.toAbsolutePath().toUri().toString()
                val outputImage = htmlFile.parent.resolve("${htmlFile.nameWithoutExtension}.png")

                println("Capturing: $absolutePath")

                page.navigate(absolutePath)

                page.waitForLoadState(LoadState.NETWORKIDLE)

                page.screenshot(
                    Page.ScreenshotOptions()
                    .setPath(outputImage)
                    .setFullPage(true))
            }

        browser.close()
    }
}