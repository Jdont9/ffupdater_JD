package de.marmaro.krt.ffupdater.app.impl

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.annotation.Keep
import androidx.annotation.MainThread
import de.marmaro.krt.ffupdater.R
import de.marmaro.krt.ffupdater.app.App
import de.marmaro.krt.ffupdater.app.entity.DisplayCategory
import de.marmaro.krt.ffupdater.app.entity.LatestVersion
import de.marmaro.krt.ffupdater.app.entity.Version
import de.marmaro.krt.ffupdater.device.ABI
import de.marmaro.krt.ffupdater.device.DeviceAbiExtractor
import de.marmaro.krt.ffupdater.network.exceptions.NetworkException
import de.marmaro.krt.ffupdater.network.github.GithubConsumer
import de.marmaro.krt.ffupdater.settings.DeviceSettingsHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.DateTimeException
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

/**
 * https://github.com/askanen/kromite (fork of Cromite, separate app: package org.askanen.kromite)
 *
 * Release tags look like "v159.0.8154.59-<commit sha>" (same scheme as Cromite). Several releases can share the
 * same Chromium version number (bug fix builds), so the version text alone can't tell whether a newer build
 * exists. To always get the latest build, the release publish date is compared with the time the installed app
 * was last installed/updated (see [getInstalledVersion] and the buildDateTime handling in
 * InstalledAppStatusFetcher.isInstalledAppOutdated).
 */
@Keep
object Kromite : AppBase() {
    override val app = App.KROMITE
    override val packageName = "org.askanen.kromite"
    override val title = R.string.kromite__title
    override val description = R.string.kromite__description
    override val installationWarning = R.string.kromite__warning
    override val downloadSource = "GitHub"
    override val icon = R.drawable.ic_logo_kromite
    override val minApiLevel = Build.VERSION_CODES.Q
    override val supportedAbis = listOf(ABI.ARM64_V8A)
    override val signatureHash = "2fdb406b171cc5e86271e0c46cdf233d7fd60f11240017cf78aaa9ea4e0c0af6"
    override val projectPage = "https://github.com/askanen/kromite"
    override val displayCategory = listOf(DisplayCategory.GOOD_PRIVACY_BROWSER)
    override val hostnameForInternetCheck = "https://api.github.com"

    /**
     * The version text is not enough (see class comment): use the time of the last install/update of the app as
     * build date, to compare it with the publish date of the latest release.
     */
    override suspend fun getInstalledVersion(packageManager: PackageManager): Version? {
        val version = super.getInstalledVersion(packageManager) ?: return null
        val lastUpdate = findLastUpdateTime(packageManager) ?: return version
        return Version(version.versionText, lastUpdate)
    }

    @Suppress("DEPRECATION")
    private suspend fun findLastUpdateTime(packageManager: PackageManager): LocalDateTime? {
        return withContext(Dispatchers.IO) {
            try {
                val millis = packageManager.getPackageInfo(packageName, 0).lastUpdateTime
                LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault())
            } catch (e: PackageManager.NameNotFoundException) {
                null
            }
        }
    }

    private fun parseReleaseDate(releaseDate: String): LocalDateTime? {
        return try {
            ZonedDateTime.parse(releaseDate, DateTimeFormatter.ISO_ZONED_DATE_TIME)
                .withZoneSameInstant(ZoneId.systemDefault())
                .toLocalDateTime()
        } catch (e: DateTimeException) {
            null
        }
    }

    @MainThread
    @Throws(NetworkException::class)
    override suspend fun fetchLatestUpdate(context: Context): LatestVersion {
        val fileName = findFileName()
        val result = GithubConsumer.findLatestRelease(
            repository = GithubConsumer.GithubRepo("askanen", "kromite", 0),
            isValidRelease = { !it.isPreRelease },
            isSuitableAsset = { it.name == fileName },
            requireReleaseDescription = false,
        )
        val tagNameWithoutPrefix = result.tagName.removePrefix("v")
        val version = tagNameWithoutPrefix.split("-")[0]
        return LatestVersion(
            downloadUrl = result.url,
            version = Version(version, parseReleaseDate(result.releaseDate)),
            publishDate = result.releaseDate,
            exactFileSizeBytesOfDownload = result.fileSizeBytes,
            fileHash = null,
        )
    }

    private fun findFileName(): String {
        // Kromite only publishes an Android arm64-v8a build (Android 10+)
        return when (DeviceAbiExtractor.findBestAbi(supportedAbis, DeviceSettingsHelper.prefer32BitApks)) {
            ABI.ARM64_V8A -> "arm64_ChromePublic.apk"
            else -> throw IllegalArgumentException("ABI is not supported")
        }
    }
}
