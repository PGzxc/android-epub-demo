package com.pgzxc.epub

import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.zip.ZipInputStream

object EpubUnzipper {

    fun unzip(epubFile: File, targetDir: File) {
        ZipInputStream(FileInputStream(epubFile)).use { zip ->
            var entry = zip.nextEntry
            while (entry != null) {
                val outFile = File(targetDir, entry.name)
                if (entry.isDirectory) {
                    outFile.mkdirs()
                } else {
                    outFile.parentFile?.mkdirs()
                    outFile.outputStream().use {
                        zip.copyTo(it)
                    }
                }
                zip.closeEntry()
                entry = zip.nextEntry
            }
        }
    }
}