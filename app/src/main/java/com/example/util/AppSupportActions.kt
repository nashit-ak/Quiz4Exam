package com.example.util

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

/**
 * Production-safe Android intent actions for Share App and Rate Us on Google Play.
 * Every intent is guarded with safe fallbacks so the app never crashes on devices
 * without Play Store or browser apps installed.
 */
object AppSupportActions {

    fun playStoreMarketUrl(packageName: String): String =
        "market://details?id=$packageName"

    fun playStoreWebUrl(packageName: String): String =
        "https://play.google.com/store/apps/details?id=$packageName"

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
