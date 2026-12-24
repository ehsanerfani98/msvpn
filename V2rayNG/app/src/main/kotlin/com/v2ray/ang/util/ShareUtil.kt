package com.v2ray.ang.util

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

/**
 * Helpers to share proxy configs through the Android system share sheet.
 */
object ShareUtil {

    private const val SHARE_DIR = "share"

    /**
     * Open the system share sheet with a plain text content (proxy URL, full config, ...).
     */
    fun shareText(context: Context, content: String, title: String? = null): Boolean {
        if (content.isBlank()) return false
        return try {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, content)
                putExtra(Intent.EXTRA_SUBJECT, title.orEmpty())
            }
            context.startActivity(Intent.createChooser(intent, title.orEmpty()))
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Save a QR code bitmap to the app cache and share it as an image.
     * Requires the FileProvider declared in AndroidManifest.xml.
     */
    fun shareImage(context: Context, bitmap: Bitmap, fileName: String, title: String? = null): Boolean {
        return try {
            val shareDir = File(context.cacheDir, SHARE_DIR).apply { mkdirs() }
            val imageFile = File(shareDir, fileName)
            FileOutputStream(imageFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }

            val uri = FileProvider.getUriForFile(
                context, "${context.packageName}.fileprovider", imageFile
            )
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, title.orEmpty())
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                clipData = ClipData.newRawUri(title.orEmpty(), uri)
            }
            context.startActivity(Intent.createChooser(intent, title.orEmpty()))
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Remove cached share images to avoid filling the cache dir.
     */
    fun cleanupShareCache(context: Context) {
        try {
            File(context.cacheDir, SHARE_DIR).deleteRecursively()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
