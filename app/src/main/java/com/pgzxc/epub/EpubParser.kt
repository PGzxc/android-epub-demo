package com.pgzxc.epub

import org.jsoup.Jsoup
import java.io.File

data class Chapter(
    val title: String,
    val href: String
)

fun parseToc(navFile: File): List<Chapter> {
    val doc = Jsoup.parse(navFile, "utf-8")
    return doc.select("nav a").map {
        Chapter(
            title = it.text(),
            href = it.attr("href")
        )
    }
}