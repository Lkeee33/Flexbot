package com.amazon.switchyard.mads.sdk.downloader;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.auth.MAPAuthenticator$3$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import com.google.gson.Gson;
import java.io.File;

/* JADX INFO: loaded from: classes18.dex */
class SharedPreferencesPayloadState {
    private static final String KEY_DOWNLOAD_FILE_PATH = "download_file_path";
    private static final String KEY_DOWNLOAD_JSON = "download_json";
    private static final String KEY_DOWNLOAD_START_TIME_EPOCH_MILLIS = "download_start_time_epoch_millis";
    private static final String KEY_DOWNLOAD_STRATEGY_JSON = "download_strategy";
    private static final String KEY_FAILURE_DETAILS_JSON = "failure_details_json";
    private static final String KEY_IS_SOURCE_VERIFIED_FOR_PATCH = "is_source_verified_for_patch";
    private static final String KEY_PATCH_POST_VERIFY_TIME_MILLIS = "patch_post_verify_time_millis";
    private static final String KEY_PATCH_TIME_MILLIS = "patch_time_millis";
    private static final String KEY_PRE_VERIFY_TIME_MILLIS = "pre_verify_time_millis";
    private static final String KEY_VERSION_STRING = "version";
    private final Gson gson = new Gson();
    private final SharedPreferences mSharedPreferences;

    public SharedPreferencesPayloadState(SharedPreferences sharedPreferences) {
        this.mSharedPreferences = sharedPreferences;
    }

    private File getFile(String str) {
        String string = this.mSharedPreferences.getString(str, null);
        if (string != null) {
            return new File(string);
        }
        return null;
    }

    private void saveFilePath(String str, File file) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.mSharedPreferences, str, file.getAbsolutePath());
    }

    private void saveJson(String str, Object obj) {
        this.mSharedPreferences.edit().putString(str, this.gson.toJson(obj)).apply();
    }

    @Nullable
    public DownloadManagerDownloader.Download getDownload() {
        return (DownloadManagerDownloader.Download) getFromJson(KEY_DOWNLOAD_JSON, DownloadManagerDownloader.Download.class);
    }

    public long getDownloadStartTimeMillis() {
        return this.mSharedPreferences.getLong(KEY_DOWNLOAD_START_TIME_EPOCH_MILLIS, 0L);
    }

    public DownloadStrategy getDownloadStrategy() {
        return (DownloadStrategy) getFromJson(KEY_DOWNLOAD_STRATEGY_JSON, DownloadStrategy.class);
    }

    @Nullable
    public Payload.FailureException.Details getFailure() {
        return (Payload.FailureException.Details) getFromJson(KEY_FAILURE_DETAILS_JSON, Payload.FailureException.Details.class);
    }

    public <T> T getFromJson(String str, Class<T> cls) {
        String string = this.mSharedPreferences.getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            return (T) this.gson.fromJson(cls, string);
        } catch (Exception unused) {
            return null;
        }
    }

    public long getPatchDurationMillis() {
        return this.mSharedPreferences.getLong(KEY_PATCH_TIME_MILLIS, 0L);
    }

    public long getPatchPostVerifyDurationMillis() {
        return this.mSharedPreferences.getLong(KEY_PATCH_POST_VERIFY_TIME_MILLIS, 0L);
    }

    public long getPatchPreVerifyDurationMillis() {
        return this.mSharedPreferences.getLong(KEY_PRE_VERIFY_TIME_MILLIS, 0L);
    }

    @Nullable
    public File getPatchedFile() {
        return getFile(KEY_DOWNLOAD_FILE_PATH);
    }

    public String getVersion() {
        return this.mSharedPreferences.getString("version", "");
    }

    public boolean isDownloadComplete() {
        return getDownload() != null && getDownload().isComplete();
    }

    public boolean isFailed() {
        return getFailure() != null;
    }

    public boolean isPatchComplete() {
        return getPatchedFile() != null;
    }

    public boolean isPatchDownload() {
        DownloadStrategy downloadStrategy = getDownloadStrategy();
        return downloadStrategy != null && downloadStrategy.getDownloadType() == DownloadType.PATCH;
    }

    public boolean isReadyForInstall() {
        if (isPatchDownload() && isPatchComplete()) {
            return true;
        }
        return !isPatchDownload() && isDownloadComplete();
    }

    public boolean isSourceApkVerifiedForPatch() {
        return this.mSharedPreferences.getBoolean(KEY_IS_SOURCE_VERIFIED_FOR_PATCH, false);
    }

    public void reset() {
        zzaz$$ExternalSyntheticOutline0.m(this.mSharedPreferences);
    }

    public void setDownload(DownloadManagerDownloader.Download download) {
        saveJson(KEY_DOWNLOAD_JSON, download);
    }

    public void setDownloadStartTimeMillis(long j2) {
        this.mSharedPreferences.edit().putLong(KEY_DOWNLOAD_START_TIME_EPOCH_MILLIS, j2).apply();
    }

    public void setDownloadStrategy(DownloadStrategy downloadStrategy) {
        saveJson(KEY_DOWNLOAD_STRATEGY_JSON, downloadStrategy);
    }

    public void setFailure(Payload.FailureException.Details details) {
        saveJson(KEY_FAILURE_DETAILS_JSON, details);
    }

    public void setLong(String str, Long l2) {
        this.mSharedPreferences.edit().putLong(str, l2.longValue()).apply();
    }

    public void setPatchDurationMillis(long j2) {
        setLong(KEY_PATCH_TIME_MILLIS, Long.valueOf(j2));
    }

    public void setPatchPostVerifyDurationMillis(long j2) {
        setLong(KEY_PATCH_POST_VERIFY_TIME_MILLIS, Long.valueOf(j2));
    }

    public void setPatchPreVerifyDurationMillis(long j2) {
        setLong(KEY_PRE_VERIFY_TIME_MILLIS, Long.valueOf(j2));
    }

    public void setPatchedFile(File file) {
        saveFilePath(KEY_DOWNLOAD_FILE_PATH, file);
    }

    public void setSourceApkVerifiedForPatch(boolean z2) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.mSharedPreferences, KEY_IS_SOURCE_VERIFIED_FOR_PATCH, z2);
    }

    public void setVersion(String str) {
        MAPAuthenticator$3$$ExternalSyntheticOutline0.m(this.mSharedPreferences, "version", str);
    }
}
