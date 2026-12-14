package com.amazon.switchyard.logging;

import javax.inject.Inject;

/* JADX INFO: loaded from: classes18.dex */
class LogUploadStarter {
    private LogConfig logConfig;
    private final LogFileManager logFilesManager;
    private LogcatCollector logcatCollector;

    @Inject
    public LogUploadStarter(LogcatCollector logcatCollector, LogFileManager logFileManager, LogConfig logConfig) {
        this.logcatCollector = logcatCollector;
        this.logFilesManager = logFileManager;
        this.logConfig = logConfig;
    }

    public void maybeUploadLogsToClearDisk() {
        if (this.logConfig.isUploadOn()) {
            this.logcatCollector.rollFileIfCollecting();
            this.logFilesManager.uploadFilesToClearDisk();
        }
    }
}
