package com.example.utils

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.domain.model.TeacherAttribution
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CsvExportHelper {
    fun buildStudentProgressCsv(
        students: List<StudentProfileEntity>,
        attempts: List<QuizAttemptEntity>,
        assignments: List<TeacherAssignmentEntity>
    ): String {
        val sb = StringBuilder()
        // UTF-8 BOM helps Excel open Arabic cleanly
        sb.append('\uFEFF')
        sb.appendLine("Chemistry Universe - ${TeacherAttribution.NAME_EN} / ${TeacherAttribution.NAME_AR}")
        sb.appendLine("Generated,${SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(Date())}")
        sb.appendLine()
        sb.appendLine("STUDENT ROSTER")
        sb.appendLine("ID,Student Name,Grade & Section,Selected,XP Bonus,Teacher Notes")
        students.forEach { s ->
            sb.appendLine("${s.id},${csvCell(s.name)},${csvCell(s.gradeSection)},${s.isSelected},${s.xpBonus},${csvCell(s.localNotes)}")
        }
        sb.appendLine()
        sb.appendLine("QUIZ ATTEMPTS")
        sb.appendLine("ID,Unit,Mode,Score,Total Questions,Percentage,Configured Sec,Elapsed Sec,Auto Submitted")
        attempts.forEach { a ->
            val pct = if (a.totalQuestions == 0) 0 else (a.score * 100) / a.totalQuestions
            sb.appendLine("${a.id},${csvCell(a.unitTitleEn)},${csvCell(a.modeLabel)},${a.score},${a.totalQuestions},$pct%,${a.configuredSeconds},${a.elapsedSeconds},${a.autoSubmitted}")
        }
        sb.appendLine()
        sb.appendLine("ASSIGNMENTS & GRADES")
        sb.appendLine("ID,Title,Unit,Tier,Target Student,Submitted,Grade,Due Date,Teacher Feedback")
        assignments.forEach { a ->
            sb.appendLine("${a.id},${csvCell(a.titleEn)},${a.unitId},${a.differentiationTrack},${csvCell(a.targetStudentName)},${a.isSubmitted},${csvCell(a.teacherGrade)},${csvCell(a.dueDateText)},${csvCell(a.teacherFeedback)}")
        }
        return sb.toString()
    }

    fun exportAndShareCsv(
        context: Context,
        filePrefix: String,
        csvContent: String
    ): Result<File> = runCatching {
        val dir = File(context.filesDir, "csv_exports").apply { mkdirs() }
        val stamp = SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(Date())
        val outFile = File(dir, "${filePrefix}_$stamp.csv")
        outFile.writeText(csvContent, Charsets.UTF_8)

        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", outFile)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Chemistry Universe Grades & Analytics CSV")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(Intent.createChooser(intent, "Share CSV Report").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        outFile
    }

    private fun csvCell(raw: String): String {
        val escaped = raw.replace("\"", "\"\"").replace("\n", " ")
        return "\"$escaped\""
    }
}
