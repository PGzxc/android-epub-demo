package com.pgzxc.epub

import android.os.Bundle
import android.webkit.WebView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import org.jsoup.Jsoup
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

@OptIn(ExperimentalMaterial3Api::class)
class ReaderActivity : ComponentActivity() {

    private lateinit var webView: WebView
    private lateinit var epubRoot: File
    private var chapters = mutableListOf<com.pgzxc.epub.Chapter>()
    private var currentChapterIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.allowFileAccess = true

        // 从assets复制EPUB文件到files目录并解压
        prepareEpub()

        setContent {
            ReaderScreen()
        }
    }

    private fun prepareEpub() {
        epubRoot = File(filesDir, "epub/book1/OEBPS")

        // 确保目录存在
        epubRoot.mkdirs()

        // 从assets复制OEBPS目录下的文件
        try {
            val files = assets.list("epub/OEBPS")
            files?.forEach { fileName ->
                val inputStream = assets.open("epub/OEBPS/$fileName")
                val outputFile = File(epubRoot, fileName)
                val outputStream = FileOutputStream(outputFile)
                inputStream.copyTo(outputStream)
                inputStream.close()
                outputStream.close()
            }
            
            // 解析目录
            parseChapters()
            
            // 加载第一章
            loadChapter(chapters[currentChapterIndex].href)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun parseChapters() {
        val navFile = File(epubRoot, "nav.xhtml")
        if (navFile.exists()) {
            val doc = Jsoup.parse(navFile, "utf-8")
            chapters = doc.select("nav a").map {
                com.pgzxc.epub.Chapter(
                    title = it.text(),
                    href = it.attr("href")
                )
            }.toMutableList()
        }
    }

    private fun loadChapter(href: String) {
        val url = "file://${epubRoot.absolutePath}/$href"
        webView.loadUrl(url)
    }

    private fun nextChapter() {
        if (currentChapterIndex < chapters.size - 1) {
            currentChapterIndex++
            loadChapter(chapters[currentChapterIndex].href)
        }
    }

    private fun previousChapter() {
        if (currentChapterIndex > 0) {
            currentChapterIndex--
            loadChapter(chapters[currentChapterIndex].href)
        }
    }

    fun applyStyle(fontSize: Int, bg: String, color: String) {
        val js = """
            document.body.style.fontSize='${fontSize}px';
            document.body.style.backgroundColor='$bg';
            document.body.style.color='$color';
        """.trimIndent()
        webView.evaluateJavascript(js, null)
    }

    fun jumpTo(chapter: com.pgzxc.epub.Chapter) {
        currentChapterIndex = chapters.indexOfFirst { it.href == chapter.href }
        loadChapter(chapter.href)
    }

    fun enableNightMode() {
        applyStyle(
            fontSize = 18,
            bg = "#000000",
            color = "#CCCCCC"
        )
    }

    @Composable
    fun ReaderScreen() {
        var showNav by remember { mutableStateOf(false) }
        var showSettings by remember { mutableStateOf(false) }
        var fontSize by remember { mutableStateOf(18) }
        var textColor by remember { mutableStateOf("#000000") }
        var bgColor by remember { mutableStateOf("#FFFFFF") }
        
        Column(modifier = Modifier.fillMaxSize()) {
            // 顶部工具栏
            TopAppBar(
                title = { Text("EPUB Reader") },
                actions = {
                    IconButton(onClick = { showSettings = !showSettings }) {
                        Text("设置")
                    }
                    IconButton(onClick = { showNav = !showNav }) {
                        Text("目录")
                    }
                }
            )
            
            // 主内容区域
            Box(modifier = Modifier
                .weight(1f)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures {_, dragAmount ->
                        when {
                            dragAmount > 50 -> previousChapter()
                            dragAmount < -50 -> nextChapter()
                        }
                    }
                }
            ) {
                AndroidView(
                    factory = { webView },
                    modifier = Modifier.fillMaxSize()
                )
                
                // 导航抽屉
                if (showNav) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color.Black.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(250.dp)
                                .background(color = Color.White)
                                .padding(16.dp)
                        ) {
                            Text(text = "目录", style = MaterialTheme.typography.headlineMedium)
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            chapters.forEach { chapter ->
                                TextButton(
                                    onClick = {
                                        jumpTo(chapter)
                                        showNav = false
                                    }
                                ) {
                                    Text(text = chapter.title)
                                }
                            }
                            
                            Spacer(modifier = Modifier.weight(1f))
                            
                            Button(
                                onClick = { showNav = false }
                            ) {
                                Text("关闭")
                            }
                        }
                    }
                }
                
                // 设置抽屉
                if (showSettings) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = Color.Black.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(250.dp)
                                .background(color = Color.White)
                                .padding(16.dp)
                        ) {
                            Text(text = "设置", style = MaterialTheme.typography.headlineMedium)
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // 字体大小调整
                            Text(text = "字体大小")
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Button(onClick = { if (fontSize > 12) fontSize--; applyStyle(fontSize, bgColor, textColor) }) {
                                    Text("A-")
                                }
                                Text(text = "$fontSize px")
                                Button(onClick = { if (fontSize < 30) fontSize++; applyStyle(fontSize, bgColor, textColor) }) {
                                    Text("A+")
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // 文字颜色选择
                            Text(text = "文字颜色")
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                                listOf("#000000", "#333333", "#666666").forEach { color ->
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(color = Color(android.graphics.Color.parseColor(color)))
                                            .clickable { textColor = color; applyStyle(fontSize, bgColor, textColor) }
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // 背景颜色选择
                            Text(text = "背景颜色")
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                                listOf("#FFFFFF", "#F5F5F5", "#E8E8E8").forEach { color ->
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(color = Color(android.graphics.Color.parseColor(color)))
                                            .clickable { bgColor = color; applyStyle(fontSize, bgColor, textColor) }
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // 夜间模式切换
                            Button(onClick = { 
                                textColor = "#CCCCCC"
                                bgColor = "#000000"
                                applyStyle(fontSize, bgColor, textColor)
                            }) {
                                Text("夜间模式")
                            }
                            
                            Spacer(modifier = Modifier.weight(1f))
                            
                            Button(
                                onClick = { showSettings = false }
                            ) {
                                Text("关闭")
                            }
                        }
                    }
                }
            }
        }
    }
}
