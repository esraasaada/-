package com.example.utils

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.example.data.local.LabReportEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.UnitEntity
import com.example.domain.model.TeacherAttribution
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

object NetworkStatusHelper {
    fun isInternetAvailable(context: Context): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return false
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }
}

object PdfExportHelper {
    private const val PAGE_WIDTH = 595
    private const val PAGE_HEIGHT = 842

    fun generateLabReportPdf(
        context: Context,
        report: LabReportEntity,
        isArabic: Boolean
    ): File {
        val doc = PdfDocument()
        var pageNum = 1
        var page = doc.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNum).create())
        var canvas = page.canvas

        drawBanner(
            canvas,
            title = if (isArabic) "عالم الكيمياء • تقرير المختبر العلمي" else "Chemistry Universe | Laboratory Report",
            subtitle = "${report.studentName} • ${report.gradeSection} • ${report.dateText} • ${TeacherAttribution.NAME_EN}"
        )

        val sections = listOf(
            (if (isArabic) "عنوان التقرير" else "Report Title") to report.title,
            (if (isArabic) "التجربة" else "Experiment") to report.experimentName,
            (if (isArabic) "الهدف" else "Objective / Purpose") to report.purpose,
            (if (isArabic) "المواد والأدوات" else "Materials") to report.materials,
            (if (isArabic) "السلامة المخبرية" else "Safety Notes") to report.safety,
            (if (isArabic) "الفرضية" else "Prediction / Hypothesis") to report.hypothesis,
            (if (isArabic) "الخطوات" else "Procedure / Steps") to report.procedure,
            (if (isArabic) "الملاحظات" else "Observations") to report.observations,
            (if (isArabic) "النتائج" else "Results") to report.results,
            (if (isArabic) "الاستنتاج" else "Conclusion") to report.conclusion,
            (if (isArabic) "أسئلة التحليل" else "Analysis Questions") to report.analysisQuestions
        )

        var y = 116f
        sections.forEach { (label, content) ->
            if (y > PAGE_HEIGHT - 110f) {
                doc.finishPage(page)
                pageNum += 1
                page = doc.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNum).create())
                canvas = page.canvas
                y = 48f
            }
            y = drawSection(canvas, label, content, y, isArabic)
        }

        doc.finishPage(page)
        val dir = File(context.filesDir, "exports").apply { mkdirs() }
        val file = File(dir, "LabReport_${report.id}_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { out -> doc.writeTo(out) }
        doc.close()
        return file
    }

    fun generateLessonPlanPdf(
        context: Context,
        plan: LessonPlanEntity,
        unitLabel: String,
        teacherName: String,
        isArabic: Boolean
    ): File {
        val doc = PdfDocument()
        var pageNum = 1
        var page = doc.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNum).create())
        var canvas = page.canvas

        drawBanner(
            canvas,
            title = if (isArabic) "عالم الكيمياء • خطة درس المعلم" else "Chemistry Universe | Teacher Lesson Plan",
            subtitle = "$unitLabel  •  $teacherName  •  ${TeacherAttribution.NAME_AR}"
        )

        val sections = listOf(
            (if (isArabic) "موضوع الدرس" else "Topic") to plan.topicTitle,
            (if (isArabic) "أهداف التعلم" else "Learning Objectives") to plan.learningObjectives,
            (if (isArabic) "المفردات الأساسية" else "Key Vocabulary") to plan.keyVocabulary,
            (if (isArabic) "خطوات الدرس" else "Lesson Steps") to plan.lessonSteps,
            (if (isArabic) "مصادر التدريس" else "Teaching Resources") to plan.teachingResources,
            (if (isArabic) "أنشطة الطالب" else "Student Activities") to plan.studentActivities,
            (if (isArabic) "التمايز والفروق الفردية" else "Differentiation") to plan.differentiation,
            (if (isArabic) "التقويم التكويني" else "Formative Assessment") to plan.formativeAssessment,
            (if (isArabic) "ملاحظات السلامة" else "Safety Notes") to plan.safetyNotes,
            (if (isArabic) "الربط بواقع دولة الإمارات" else "UAE Real-Life Connection") to plan.uaeConnection
        )

        var y = 116f
        sections.forEach { (label, content) ->
            if (y > PAGE_HEIGHT - 110f) {
                doc.finishPage(page)
                pageNum += 1
                page = doc.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNum).create())
                canvas = page.canvas
                y = 48f
            }
            y = drawSection(canvas, label, content, y, isArabic)
        }

        doc.finishPage(page)
        val dir = File(context.filesDir, "exports").apply { mkdirs() }
        val file = File(dir, "LessonPlan_${plan.id}_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { out -> doc.writeTo(out) }
        doc.close()
        return file
    }

    fun generateCertificatePdf(
        context: Context,
        studentName: String,
        teacherName: String,
        achievementTitle: String,
        completedLessons: Int,
        totalLessons: Int,
        bestQuizPercent: Int,
        labsDoneCount: Int,
        certificateId: String = "CU-G10-${UUID.randomUUID().toString().take(8).uppercase()}"
    ): File {
        val doc = PdfDocument()
        val w = 842
        val h = 595
        val page = doc.startPage(PdfDocument.PageInfo.Builder(w, h, 1).create())
        val canvas = page.canvas

        // Crisp bright printable background with soft turquoise top tint
        canvas.drawColor(Color.WHITE)
        val topTint = Paint().apply { color = Color.parseColor("#ECFAFB") }
        canvas.drawRoundRect(RectF(28f, 28f, w - 28f, h - 28f), 20f, 20f, topTint)

        val outerBorder = Paint().apply {
            color = Color.parseColor("#008B84")
            style = Paint.Style.STROKE
            strokeWidth = 6f
        }
        canvas.drawRoundRect(RectF(24f, 24f, w - 24f, h - 24f), 20f, 20f, outerBorder)

        val innerBorder = Paint().apply {
            color = Color.parseColor("#D49B1A")
            style = Paint.Style.STROKE
            strokeWidth = 2.5f
        }
        canvas.drawRoundRect(RectF(38f, 38f, w - 38f, h - 38f), 14f, 14f, innerBorder)

        val innerCard = Paint().apply { color = Color.WHITE }
        canvas.drawRoundRect(RectF(56f, 56f, w - 56f, h - 56f), 12f, 12f, innerCard)

        fun drawCenteredBlock(text: String, paint: TextPaint, topY: Float): Float {
            val safe = text.ifBlank { "-" }
            val layout = StaticLayout.Builder
                .obtain(safe, 0, safe.length, paint, w - 160)
                .setAlignment(Layout.Alignment.ALIGN_CENTER)
                .setLineSpacing(5f, 1.1f)
                .build()
            canvas.save()
            canvas.translate(80f, topY)
            layout.draw(canvas)
            canvas.restore()
            return topY + layout.height
        }

        val brandPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#007A74")
            textSize = 15f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        var curY = drawCenteredBlock("CHEMISTRY UNIVERSE  |  عالم الكيمياء", brandPaint, 74f) + 14f

        val headingPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#0F2038")
            textSize = 27f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        curY = drawCenteredBlock("Certificate of Completion • شهادة إتمام", headingPaint, curY) + 14f

        val subPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#475569")
            textSize = 15f
        }
        curY = drawCenteredBlock("Awarded to / تُمنح للطالب(ة)", subPaint, curY) + 10f

        val namePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#B45309")
            textSize = 28f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        curY = drawCenteredBlock(studentName, namePaint, curY) + 16f

        val descText =
            "For completing / لإتمام: $achievementTitle\n\n" +
                "Lessons: $completedLessons / $totalLessons   •   Best Quiz: $bestQuizPercent%   •   Virtual Labs: $labsDoneCount"
        val descPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1E293B")
            textSize = 15f
        }
        drawCenteredBlock(descText, descPaint, curY)

        val dateStr = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val footerPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#5B48D6")
            textSize = 13.5f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val leftText = "Teacher / المعلمة: $teacherName\n${TeacherAttribution.NAME_EN} | ${TeacherAttribution.NAME_AR}"
        val leftLayout = StaticLayout.Builder
            .obtain(leftText, 0, leftText.length, footerPaint, 380)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .build()
        canvas.save()
        canvas.translate(80f, h - 110f)
        leftLayout.draw(canvas)
        canvas.restore()

        val rightText = "Date / التاريخ: $dateStr\nID: $certificateId"
        val rightLayout = StaticLayout.Builder
            .obtain(rightText, 0, rightText.length, footerPaint, 300)
            .setAlignment(Layout.Alignment.ALIGN_OPPOSITE)
            .build()
        canvas.save()
        canvas.translate(w - 380f, h - 110f)
        rightLayout.draw(canvas)
        canvas.restore()

        doc.finishPage(page)
        val dir = File(context.filesDir, "exports").apply { mkdirs() }
        val file = File(dir, "Chemistry_Certificate_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { out -> doc.writeTo(out) }
        doc.close()
        return file
    }

    fun generateClassReportPdf(
        context: Context,
        teacherName: String,
        units: List<UnitEntity>,
        students: List<StudentProfileEntity>,
        attempts: List<QuizAttemptEntity>,
        assignments: List<TeacherAssignmentEntity>,
        completedLessons: Int,
        totalLessons: Int,
        completedLabs: Int,
        isArabic: Boolean
    ): File {
        val doc = PdfDocument()
        var pageNum = 1
        var page = doc.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNum).create())
        var canvas = page.canvas

        val dateStr = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(Date())
        drawBanner(
            canvas,
            title = if (isArabic) "عالم الكيمياء • تقرير أداء الصف والتحليلات" else "Chemistry Universe | Cohort Progress Report",
            subtitle = "$teacherName • $dateStr • ${TeacherAttribution.NAME_EN}"
        )

        val submittedTasks = assignments.count { it.isSubmitted }
        val avgQuizAll = if (attempts.isEmpty()) 0 else {
            attempts.map { if (it.totalQuestions == 0) 0 else (it.score * 100) / it.totalQuestions }.average().toInt()
        }
        val unitBreakdown = units.sortedBy { it.orderIndex }.joinToString("\n") { u ->
            val uAttempts = attempts.filter { it.unitId == u.id }
            val uAvg = if (uAttempts.isEmpty()) "-" else "${uAttempts.map { if (it.totalQuestions == 0) 0 else (it.score * 100) / it.totalQuestions }.average().toInt()}%"
            "U${u.orderIndex} (${if (isArabic) u.titleAr else u.titleEn}): Attempts=${uAttempts.size}, Avg=$uAvg"
        }
        val rosterSummary = if (students.isEmpty()) {
            if (isArabic) "لا يوجد طلاب مسجلون حالياً في القائمة المحلية." else "No local student roster profiles saved."
        } else {
            students.joinToString("\n") { s ->
                val mark = if (s.isSelected) "*" else "-"
                "$mark ${s.name} | ${s.gradeSection} | ${s.localNotes}"
            }
        }

        val sections = listOf(
            (if (isArabic) "ملخص الصف" else "Cohort Overview") to
                "Students: ${students.size} | Lessons Done: $completedLessons/$totalLessons | Labs Done: $completedLabs | Quiz Attempts: ${attempts.size} (Avg $avgQuizAll%) | Submitted Tasks: $submittedTasks/${assignments.size}",
            (if (isArabic) "أداء الوحدات (1-5)" else "Unit Performance (Units 1-5)") to unitBreakdown,
            (if (isArabic) "قائمة الطلبة المسجلين" else "Student Roster") to rosterSummary
        )

        var y = 116f
        sections.forEach { (label, content) ->
            if (y > PAGE_HEIGHT - 120f) {
                doc.finishPage(page)
                pageNum += 1
                page = doc.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNum).create())
                canvas = page.canvas
                y = 48f
            }
            y = drawSection(canvas, label, content, y, isArabic)
        }

        doc.finishPage(page)
        val dir = File(context.filesDir, "exports").apply { mkdirs() }
        val file = File(dir, "ClassReport_${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { out -> doc.writeTo(out) }
        doc.close()
        return file
    }

    private fun drawBanner(canvas: Canvas, title: String, subtitle: String) {
        val headerPaint = Paint().apply { color = Color.parseColor("#0F2038") }
        canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), 96f, headerPaint)
        val accentPaint = Paint().apply { color = Color.parseColor("#00B4A6") }
        canvas.drawRect(0f, 92f, PAGE_WIDTH.toFloat(), 96f, accentPaint)

        val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 16.5f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val subtitlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#B8F8F4")
            textSize = 10.5f
        }
        val titleLayout = StaticLayout.Builder
            .obtain(title, 0, title.length, titlePaint, PAGE_WIDTH - 72)
            .build()
        canvas.save()
        canvas.translate(36f, 22f)
        titleLayout.draw(canvas)
        canvas.restore()

        val subLayout = StaticLayout.Builder
            .obtain(subtitle, 0, subtitle.length, subtitlePaint, PAGE_WIDTH - 72)
            .build()
        canvas.save()
        canvas.translate(36f, 52f)
        subLayout.draw(canvas)
        canvas.restore()
    }

    private fun drawSection(
        canvas: Canvas,
        label: String,
        body: String,
        startY: Float,
        isArabic: Boolean
    ): Float {
        val labelPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#00796B")
            textSize = 11f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#111827")
            textSize = 10f
        }
        val textWidth = PAGE_WIDTH - 72
        val labelLayout = StaticLayout.Builder
            .obtain(label, 0, label.length, labelPaint, textWidth)
            .setAlignment(if (isArabic) Layout.Alignment.ALIGN_OPPOSITE else Layout.Alignment.ALIGN_NORMAL)
            .build()
        canvas.save()
        canvas.translate(36f, startY)
        labelLayout.draw(canvas)
        canvas.restore()

        val bodyText = body.ifBlank { "-" }
        val bodyLayout = StaticLayout.Builder
            .obtain(bodyText, 0, bodyText.length, bodyPaint, textWidth)
            .setAlignment(if (isArabic) Layout.Alignment.ALIGN_OPPOSITE else Layout.Alignment.ALIGN_NORMAL)
            .setLineSpacing(2f, 1.05f)
            .build()
        val bodyY = startY + labelLayout.height + 2f
        canvas.save()
        canvas.translate(36f, bodyY)
        bodyLayout.draw(canvas)
        canvas.restore()

        return bodyY + bodyLayout.height + 9f
    }

    fun copyFileToUri(context: Context, source: File, destUri: Uri): Boolean {
        return runCatching {
            context.contentResolver.openOutputStream(destUri)?.use { out ->
                source.inputStream().use { input -> input.copyTo(out) }
            }
            true
        }.getOrDefault(false)
    }

    fun sharePdf(context: Context, file: File) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share PDF"))
    }

    fun printPdf(context: Context, file: File, jobName: String) {
        val pm = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager ?: return
        val adapter = object : PrintDocumentAdapter() {
            override fun onLayout(
                oldAttributes: PrintAttributes?,
                newAttributes: PrintAttributes,
                cancellationSignal: CancellationSignal?,
                callback: LayoutResultCallback,
                extras: Bundle?
            ) {
                if (cancellationSignal?.isCanceled == true) {
                    callback.onLayoutCancelled()
                    return
                }
                val info = PrintDocumentInfo.Builder(file.name)
                    .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                    .setPageCount(PrintDocumentInfo.PAGE_COUNT_UNKNOWN)
                    .build()
                callback.onLayoutFinished(info, true)
            }

            override fun onWrite(
                pages: Array<out PageRange>?,
                destination: ParcelFileDescriptor,
                cancellationSignal: CancellationSignal?,
                callback: WriteResultCallback
            ) {
                runCatching {
                    FileInputStream(file).use { input ->
                        FileOutputStream(destination.fileDescriptor).use { output ->
                            input.copyTo(output)
                        }
                    }
                    callback.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
                }.onFailure { err ->
                    callback.onWriteFailed(err.message)
                }
            }
        }
        pm.print(jobName, adapter, null)
    }
}
