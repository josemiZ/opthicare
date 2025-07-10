package com.crombie.opthicare.presentation.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.pdf.PdfDocument
import android.os.Environment
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.core.content.FileProvider
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.navigation.PatientUI
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun captureComposableAsBitmapA4(
    context: Context,
    content: @Composable () -> Unit,
    onCaptured: (Bitmap) -> Unit
) {
    val widthPx = 2480
    val heightPx = 3508

    val composeView = ComposeView(context).apply {
        setContent {
            content()
        }
    }

    // Agregar la vista temporal a un contenedor oculto
    val rootView = (context as? Activity)?.window?.decorView as? ViewGroup
    rootView?.addView(composeView, ViewGroup.LayoutParams(widthPx, heightPx))

    composeView.viewTreeObserver.addOnGlobalLayoutListener(object :
        ViewTreeObserver.OnGlobalLayoutListener {
        override fun onGlobalLayout() {
            if (composeView.isAttachedToWindow) {
                composeView.viewTreeObserver.removeOnGlobalLayoutListener(this)

                val bitmap = Bitmap.createBitmap(widthPx, heightPx, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bitmap)
                composeView.draw(canvas)

                onCaptured(bitmap)

                // Remover la vista temporal
                rootView?.removeView(composeView)
            }
        }
    })
}

fun getDate(isSimple: Boolean): String {
    val pattern = if (isSimple) "dd/MM/yyyy" else "ddMMyyyyHHmm"
    val sdf = SimpleDateFormat(pattern, Locale.getDefault())
    return sdf.format(Date())
}

fun createPdfFromBitmap(context: Context, bitmap: Bitmap, patientUI: PatientUI): File {
    val pdfDocument = PdfDocument()
    val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
    val page = pdfDocument.startPage(pageInfo)

    val canvas = page.canvas
    canvas.drawBitmap(bitmap, 0f, 0f, null)

    pdfDocument.finishPage(page)


    val pdfFileName = patientUI.documentNumber.orEmpty() +
            "${patientUI.name}${patientUI.lastName}" +
            getDate(false)

    val file = File(context.cacheDir, "Result test $pdfFileName.pdf")
    pdfDocument.writeTo(FileOutputStream(file))
    pdfDocument.close()

    return file
}

fun anyPdfExistsInCache(context: Context): Boolean {
    val files = context.cacheDir.listFiles()
    return files?.any { it.extension == "pdf" } == true
}

fun deletePdfFromCache(context: Context, fileName: String): Boolean {
    val file = File(context.cacheDir, fileName)
    return if (file.exists()) {
        file.delete()
    } else {
        false
    }
}

fun sharePdf(context: Context, file: File) {
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.provider", file)
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "application/pdf"
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_report)))
}

fun downloadAndOpenPdf(context: Context, pdfFile: File) {
    val downloadsDir =
        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
    val targetFile = File(downloadsDir, pdfFile.name)

    try {
        pdfFile.copyTo(targetFile, overwrite = true)

        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            targetFile
        )

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        context.startActivity(
            Intent.createChooser(
                intent,
                context.getString(R.string.open_pdf_with)
            )
        )

    } catch (e: Exception) {
        Toast.makeText(context, "Error saving or opening PDF: ${e.message}", Toast.LENGTH_LONG)
            .show()
    }
}

fun getPdfListFromCache(context: Context): List<File> {
    val files = context.cacheDir.listFiles()
    return files?.filter { it.extension.equals("pdf", ignoreCase = true) } ?: emptyList()
}