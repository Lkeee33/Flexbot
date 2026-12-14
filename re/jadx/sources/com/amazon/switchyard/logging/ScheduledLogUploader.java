package com.amazon.switchyard.logging;

import android.content.SharedPreferences;
import android.os.Handler;
import android.util.Log;
import com.amazon.switchyard.logging.util.HandlerFactory;
import com.amazon.switchyard.logging.util.LogConstants;
import com.amazon.switchyard.logging.util.TimeHelper;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes18.dex */
@Singleton
class ScheduledLogUploader implements SharedPreferences.OnSharedPreferenceChangeListener {
    private static final String TAG = "com.amazon.switchyard.logging.ScheduledLogUploader";
    private long lastUploadTimeUtcMillis;
    private final LogConfig logConfig;
    private final Handler logUploadHandler;
    private final LogUploadStarter logUploadStarter;
    private final RemoteLoggingSdkEventPublisher remoteLoggingSdkEventPublisher;
    private final TimeHelper timeHelper;
    private final UploadRunnable uploadRunnable = new UploadRunnable(this, 0);

    public class UploadRunnable implements Runnable {
        private UploadRunnable() {
        }

        public /* synthetic */ UploadRunnable(ScheduledLogUploader scheduledLogUploader, int i2) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ScheduledLogUploader.this.remoteLoggingSdkEventPublisher.storeUploadInitiatedReason("PeriodicTimer");
                ScheduledLogUploader scheduledLogUploader = ScheduledLogUploader.this;
                scheduledLogUploader.lastUploadTimeUtcMillis = scheduledLogUploader.timeHelper.uptimeMillis();
                ScheduledLogUploader.this.logUploadStarter.maybeUploadLogsToClearDisk();
            } catch (RuntimeException e2) {
                Log.wtf(ScheduledLogUploader.TAG, "Error starting scheduled upload.", e2);
            }
            ScheduledLogUploader.this.updateSchedule();
        }
    }

    @Inject
    public ScheduledLogUploader(LogUploadStarter logUploadStarter, LogConfig logConfig, HandlerFactory handlerFactory, TimeHelper timeHelper, SharedPreferencesWrapper sharedPreferencesWrapper, RemoteLoggingSdkEventPublisher remoteLoggingSdkEventPublisher) {
        this.lastUploadTimeUtcMillis = 0L;
        this.logUploadHandler = handlerFactory.create(TAG);
        this.logUploadStarter = logUploadStarter;
        this.logConfig = logConfig;
        this.timeHelper = timeHelper;
        this.remoteLoggingSdkEventPublisher = remoteLoggingSdkEventPublisher;
        this.lastUploadTimeUtcMillis = timeHelper.uptimeMillis();
        sharedPreferencesWrapper.registerForUpdates(this);
    }

    private void reSchedule(long j2) {
        unSchedule();
        this.logUploadHandler.postAtTime(this.uploadRunnable, j2);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (LogConstants.SYNC_INTERVAL.equals(str) || LogConstants.SYNC_STATUS.equals(str) || LogConstants.LOG_UPLOADING.equals(str)) {
            updateSchedule();
        }
    }

    public void schedule() {
        long jUptimeMillis = this.lastUploadTimeUtcMillis;
        if (jUptimeMillis == 0) {
            jUptimeMillis = this.timeHelper.uptimeMillis();
        }
        reSchedule(jUptimeMillis + this.logConfig.getSyncIntervalMillis());
    }

    public void unSchedule() {
        this.logUploadHandler.removeCallbacksAndMessages(null);
    }

    public void updateSchedule() {
        if (this.logConfig.isUploadOn() && this.logConfig.getIsSyncRunning()) {
            schedule();
        } else {
            unSchedule();
        }
    }
}
