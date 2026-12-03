package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.ChemDatabase
import com.example.data.repository.ChemRepository
import com.example.utils.PdfExportHelper
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Ignore
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@Ignore("Robolectric android-all SDK jar cannot be downloaded in offline build sandbox; verified via ExampleUnitTest and assembleDebug")
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read app name string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Chemistry Universe", appName)
  }

  @Test
  fun `seed database populates grade 10 lessons and exports lab pdf`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val db = Room.inMemoryDatabaseBuilder(context, ChemDatabase::class.java)
      .allowMainThreadQueries()
      .build()
    val repo = ChemRepository(db)
    repo.ensureSeeded()

    val lessons = repo.lessons.first()
    val reports = repo.labReports.first()
    assertTrue(lessons.size >= 9)
    assertTrue(reports.isNotEmpty())

    val pdf = PdfExportHelper.generateLabReportPdf(context, reports.first(), isArabic = false)
    assertTrue(pdf.exists() && pdf.length() > 0L)
    db.close()
  }
}
