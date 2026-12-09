package `in`.bitware.quiz4exam.util

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.widget.Toast
import java.security.SecureRandom

/**
 * Production-safe Android intent actions for Share App, Rate Us on Google Play,
 * and General App Support / Issue Reporting.
 * Every intent is guarded with safe fallbacks so the app never crashes on devices
 * without Play Store, email, or browser apps installed.
 */
object AppSupportActions {

    private const val PREFS_NAME = "quiz4exam_offline_prefs"
    private const val KEY_INSTALL_SUPPORT_UID = "install_support_uid"
    const val APP_SUPPORT_EMAIL_SUBJECT = "Quiz4Exam App Support / Issue Report"

    fun playStoreMarketUrl(packageName: String): String =
        "market://details?id=$packageName"

    fun playStoreWebUrl(packageName: String): String =
        "https://play.google.com/store/apps/details?id=$packageName"

    /**
     * Returns a persistent, non-PII 10-digit installation Support UID stored locally
     * so support requests can reference an installation without collecting personal data.
     */
    fun getOrCreateSupportUid(context: Context): String {
        return try {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val existing = prefs.getString(KEY_INSTALL_SUPPORT_UID, null)
            if (!existing.isNullOrBlank() && existing.length == 10) {
                existing
            } else {
                val random = SecureRandom()
                val generated = buildString(10) {
                    append(1 + random.nextInt(9))
                    repeat(9) { append(random.nextInt(10)) }
                }
                prefs.edit().putString(KEY_INSTALL_SUPPORT_UID, generated).apply()
                generated
            }
        } catch (_: Throwable) {
            "0000000000"
        }
    }

    fun buildAppSupportEmailBody(
        userUid: String,
        appVersion: String,
        manufacturer: String = Build.MANUFACTURER,
        model: String = Build.MODEL,
        osRelease: String = Build.VERSION.RELEASE,
        sdkInt: Int = Build.VERSION.SDK_INT
    ): String {
        val deviceText = listOf(manufacturer, model)
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .joinToString(" ")
            .ifEmpty { "Unknown" }

        return """
Describe your issue or feedback below:
----------------------------------------


----------------------------------------
App Diagnostics (Please keep intact):
• App: Quiz4Exam (v$appVersion)
• Support ID (UID): $userUid
• Device: $deviceText
• Android OS: $osRelease (SDK $sdkInt)
        """.trimIndent()
    }

    fun createAppSupportEmailIntent(
        userUid: String,
        appVersion: String
    ): Intent {
        val body = buildAppSupportEmailBody(
            userUid = userUid,
            appVersion = appVersion
        )
        return Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${AppConstants.SUPPORT_EMAIL}")).apply {
            putExtra(Intent.EXTRA_EMAIL, arrayOf(AppConstants.SUPPORT_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, APP_SUPPORT_EMAIL_SUBJECT)
            putExtra(Intent.EXTRA_TEXT, body)
        }
    }

    fun createAppSupportEmailChooserIntent(
        context: Context,
        emailIntent: Intent,
        currentLanguage: String = "en"
    ): Intent {
        return Intent.createChooser(
            emailIntent,
            AppStrings.reportEmailChooserTitle(currentLanguage)
        ).apply {
            if (context !is Activity) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }
    }

    fun sendAppSupportEmail(
        context: Context,
        userUid: String,
        appVersion: String,
        currentLanguage: String = "en"
    ) {
        val emailIntent = createAppSupportEmailIntent(
            userUid = userUid,
            appVersion = appVersion
        )
        val chooserIntent = createAppSupportEmailChooserIntent(
            context = context,
            emailIntent = emailIntent,
            currentLanguage = currentLanguage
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

    fun shareApp(context: Context, currentLanguage: String) {
        val shareText = AppStrings.shareAppMessage(currentLanguage, context.packageName)
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, AppStrings.appTitle(currentLanguage))
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        val chooserIntent = Intent.createChooser(
            sendIntent,
            AppStrings.shareAppChooserTitle(currentLanguage)
        ).apply {
            if (context !is Activity) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }
        try {
            context.startActivity(chooserIntent)
        } catch (_: Throwable) {
            Toast.makeText(
                context,
                AppStrings.shareAppUnavailableToast(currentLanguage),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    const val PLAY_STORE_PACKAGE = "com.android.vending"

    fun createRateMarketIntent(context: Context, packageName: String = context.packageName): Intent {
        return Intent(Intent.ACTION_VIEW, Uri.parse(playStoreMarketUrl(packageName))).apply {
            setPackage(PLAY_STORE_PACKAGE)
            if (context !is Activity) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }
    }

    fun rateApp(context: Context, currentLanguage: String) {
        val packageName = context.packageName
        val marketIntent = createRateMarketIntent(context, packageName)
        try {
            context.startActivity(marketIntent)
        } catch (_: ActivityNotFoundException) {
            openPlayStoreWebFallback(context, packageName, currentLanguage)
        } catch (_: Throwable) {
            openPlayStoreWebFallback(context, packageName, currentLanguage)
        }
    }

    private fun openPlayStoreWebFallback(
        context: Context,
        packageName: String,
        currentLanguage: String
    ) {
        val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(playStoreWebUrl(packageName))).apply {
            if (context !is Activity) {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }
        try {
            context.startActivity(webIntent)
        } catch (_: Throwable) {
            Toast.makeText(
                context,
                AppStrings.rateUsUnavailableToast(currentLanguage),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
