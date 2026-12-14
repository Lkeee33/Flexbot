package com.amazon.switchyard.logging;

import android.util.Log;
import com.amazon.switchyard.logging.util.LogConstants;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes18.dex */
@Singleton
class LogConfig {
    private static final String TAG = "com.amazon.switchyard.logging.LogConfig";
    private final SharedPreferencesWrapper sharedPreferencesWrapper;

    @Inject
    public LogConfig(SharedPreferencesWrapper sharedPreferencesWrapper) {
        this.sharedPreferencesWrapper = sharedPreferencesWrapper;
    }

    public boolean getCaptureCurrentProcess() {
        return this.sharedPreferencesWrapper.getBoolean(LogConstants.CAPTURE_LOGS_FOR_CURRENT_PROCESS, false);
    }

    public boolean getIsSyncRunning() {
        return this.sharedPreferencesWrapper.getBoolean(LogConstants.SYNC_STATUS, true);
    }

    public String getLogExclusionRule() {
        return this.sharedPreferencesWrapper.getString(LogConstants.EXCLUSION_RULE, "");
    }

    public String getLogsEndpoint() {
        return this.sharedPreferencesWrapper.getString(LogConstants.LOGS_ENDPOINT, LogConstants.S3);
    }

    public int getMaxLogUploadRetryCount() {
        return 3;
    }

    public int getMaxRotatedLogCount() {
        return this.sharedPreferencesWrapper.getInt(LogConstants.FILE_QUANTITY, 4);
    }

    public MetricsGranularity getMetricsGranularity() {
        return MetricsGranularity.valueOf(this.sharedPreferencesWrapper.getString(LogConstants.METRICS_GRANULARITY, MetricsGranularity.FAILURE_ONLY.toString()));
    }

    public int getRotatedLogFileSize() {
        return this.sharedPreferencesWrapper.getInt(LogConstants.FILE_SIZE, 250000);
    }

    public boolean getStringBytesLengthEnabled() {
        return this.sharedPreferencesWrapper.getBoolean(LogConstants.STRING_BYTES_LENGTH_ENABLED, false);
    }

    public long getSyncIntervalMillis() {
        return TimeUnit.MINUTES.toMillis(getSyncIntervalMinutes());
    }

    public int getSyncIntervalMinutes() {
        return this.sharedPreferencesWrapper.getInt(LogConstants.SYNC_INTERVAL, 10);
    }

    public int getSyncIntervalSeconds() {
        return (int) TimeUnit.MINUTES.toSeconds(getSyncIntervalMinutes());
    }

    public String getUserId() {
        return this.sharedPreferencesWrapper.getString("userid", "unknown");
    }

    public boolean isUploadOn() {
        return this.sharedPreferencesWrapper.getBoolean(LogConstants.LOG_UPLOADING, false);
    }

    public void setCaptureCurrentProcess(boolean z2) {
        this.sharedPreferencesWrapper.putBoolean(LogConstants.CAPTURE_LOGS_FOR_CURRENT_PROCESS, z2);
    }

    public void setFileUploadingOn(boolean z2) {
        this.sharedPreferencesWrapper.putBoolean(LogConstants.LOG_UPLOADING, z2);
    }

    public void setIsSyncRunning(boolean z2) {
        this.sharedPreferencesWrapper.putBoolean(LogConstants.SYNC_STATUS, z2);
    }

    public void setLogExclusionRule(String str) {
        this.sharedPreferencesWrapper.putString(LogConstants.EXCLUSION_RULE, str);
    }

    public void setLogsEndpoint(String str) {
        this.sharedPreferencesWrapper.putString(LogConstants.LOGS_ENDPOINT, str);
    }

    public void setMaxRotatedLogCount(int i2) {
        if (i2 < 1 || i2 > 20) {
            Log.w(TAG, "New file quantity outside boundaries. Expected between 1 and 20 but received " + i2);
            return;
        }
        this.sharedPreferencesWrapper.putInt(LogConstants.FILE_QUANTITY, i2);
        Log.i(TAG, "Max rotated file quantity updated to " + i2);
    }

    public void setMetricsGranularity(String str) {
        MetricsGranularity metricsGranularity = MetricsGranularity.FAILURE_ONLY;
        if (str.equals(LogConstants.DISABLE_ALL_METRICS)) {
            metricsGranularity = MetricsGranularity.NONE;
        } else if (str.equals(LogConstants.GRANULAR_METRICS)) {
            metricsGranularity = MetricsGranularity.GRANULAR;
        }
        this.sharedPreferencesWrapper.putString(LogConstants.METRICS_GRANULARITY, metricsGranularity.name());
    }

    public void setRotatedLogFileSize(int i2) {
        if (i2 < 1000 || i2 > 250000) {
            Log.w(TAG, "New filesize outside boundaries. Expected between 1000 and 250000 but received " + i2);
            return;
        }
        this.sharedPreferencesWrapper.putInt(LogConstants.FILE_SIZE, i2);
        Log.i(TAG, "Max rotated file size updated to " + i2);
    }

    public void setStringBytesLengthEnabled(boolean z2) {
        this.sharedPreferencesWrapper.putBoolean(LogConstants.STRING_BYTES_LENGTH_ENABLED, z2);
    }

    public void setSyncIntervalMinutes(int i2) {
        if (i2 < 0 || i2 > 240) {
            Log.w(TAG, "New sync interval outside boundaries. Expected between 0 and 240 but received " + i2);
            return;
        }
        this.sharedPreferencesWrapper.putInt(LogConstants.SYNC_INTERVAL, i2);
        Log.i(TAG, "Sync interval updated to " + i2 + " minutes");
    }

    public void updateForUserId(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.sharedPreferencesWrapper.putString("userid", str);
    }
}
