package com.sierracode.autocontrol.core.util

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import java.nio.file.Files

class FileUtilsTest {

    @Test
    fun `getFile resolves relative attachment names under the attachments directory`() {
        val directory = Files.createTempDirectory("autocontrol-attachments").toFile()
        try {
            val file = FileUtils.getFile(directory, "legacy/path/img_123.jpg")

            assertNotNull(file)
            assertEquals(directory.resolve("img_123.jpg"), file)
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun `deleteFiles removes attachments from their directory`() {
        val directory = Files.createTempDirectory("autocontrol-attachments").toFile()
        try {
            directory.resolve("receipt.jpg").writeText("receipt")

            FileUtils.deleteFiles(directory)

            assertEquals(0, directory.listFiles()?.size)
        } finally {
            directory.deleteRecursively()
        }
    }
}
