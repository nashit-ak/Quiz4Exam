package `in`.bitware.quiz4exam.util

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.widget.Toast
import `in`.bitware.quiz4exam.BuildConfig

/**
 * Application constants and centralized report dispatching logic.
 */
object AppConstants {
    const val SUPPORT_EMAIL = "bitware.in@gmail.com"

    /**
     * Pre-fills and launches an implicit ACTION_SENDTO intent for reporting question issues.
     * Follows the format:
     * Subject: "[Question Issue Report] - Subject: {subjectName} | Level: {levelNumber} | UID: {questionUID}"
     * Body:
     * "Issue Type: {selectedIssueType}
     * Question UID: {questionUID}
     * Question: {questionText}
     * Reported Reason: {optionalUserComment}
     *
     * ----------------------------
     * App Version: {appVersion}
     * Device: {deviceInfo}"
     */
    fun buildReportEmailSubject(subjectName: String, levelNumber: Int, questionUID: String): String {
        return "[Question Issue Report] - Subject: $subjectName | Level: $levelNumber | UID: $questionUID"
    }

    fun buildReportEmailBody(
        questionUID: String,
        questionText: String,
        selectedIssueType: String,
        optionalUserComment: String,
        appVersion: String,
        deviceInfo: String
    ): String {
        val reportedReason = optionalUserComment.trim().ifEmpty { "N/A" }
        return """
Issue Type: $selectedIssueType
Question UID: $questionUID
Question: $questionText
Reported Reason: $reportedReason

----------------------------
App Version: $appVersion
Device: $deviceInfo
        """.trimIndent()
    }

    fun createQuestionIssueReportIntent(
        subjectName: String,
        levelNumber: Int,
        questionUID: String,
        questionText: String,
        selectedIssueType: String,
        optionalUserComment: String = "",
        appVersion: String = "${BuildConfig.VERSION_NAME} (Build ${BuildConfig.VERSION_CODE})",
        deviceInfo: String = "${Build.MANUFACTURER} ${Build.MODEL} (Android ${Build.VERSION.RELEASE}, API ${Build.VERSION.SDK_INT})"
    ): Intent {
        val emailSubject = buildReportEmailSubject(subjectName, levelNumber, questionUID)
        val emailBody = buildReportEmailBody(
            questionUID = questionUID,
            questionText = questionText,
            selectedIssueType = selectedIssueType,
            optionalUserComment = optionalUserComment,
            appVersion = appVersion,
            deviceInfo = deviceInfo
        )

        return Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$SUPPORT_EMAIL")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(SUPPORT_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, emailSubject)
            putExtra(Intent.EXTRA_TEXT, emailBody)
        }
    }

    fun createQuestionIssueReportChooserIntent(
        context: Context,
        emailIntent: Intent,
        chooserTitle: String = "Choose an email app"
    ): Intent {
        return Intent.createChooser(emailIntent, chooserTitle).apply {
            if (context !is Activity) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }
    }

    fun sendQuestionIssueReport(
        context: Context,
        subjectName: String,
        levelNumber: Int,
        questionUID: String,
        questionText: String,
        selectedIssueType: String,
        optionalUserComment: String = "",
        currentLanguage: String = "en"
    ) {
        val emailIntent = createQuestionIssueReportIntent(
            subjectName = subjectName,
            levelNumber = levelNumber,
            questionUID = questionUID,
            questionText = questionText,
            selectedIssueType = selectedIssueType,
            optionalUserComment = optionalUserComment
        )
        val chooserIntent = createQuestionIssueReportChooserIntent(
            context = context,
            emailIntent = emailIntent,
            chooserTitle = AppStrings.reportEmailChooserTitle(currentLanguage)
        )

        try {
            context.startActivity(chooserIntent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                context,
                AppStrings.noEmailAppFoundToast(currentLanguage),
                Toast.LENGTH_LONG
            ).show()
        } catch (_: Throwable) {
            Toast.makeText(
                context,
                AppStrings.noEmailAppFoundToast(currentLanguage),
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
