package com.amazon.switchyard.logging;

import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.pickup.multicyclepickup.metrics.MultiCyclePickupMetricsDelegate;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.amazon.switchyard.logging.util.LogConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
class RemoteLoggingSdkEventPublisher {
    private final Map<Long, String> initiatedUploadReasonCache = new HashMap();
    private final LogConfig logConfig;
    private final LogDeviceInfo logDeviceInfo;
    private final IRabbitEventClient rabbitEventClient;

    public RemoteLoggingSdkEventPublisher(IRabbitEventClient iRabbitEventClient, LogConfig logConfig, LogDeviceInfo logDeviceInfo) {
        this.rabbitEventClient = iRabbitEventClient;
        this.logConfig = logConfig;
        this.logDeviceInfo = logDeviceInfo;
    }

    private void recordLogUploadFailure(int i2, String str, String str2, String str3) {
        if (isFailureOrGranular()) {
            this.rabbitEventClient.record(this.rabbitEventClient.create(EventNames.LOGGING_SDK_MADE_API_CALL).addAttribute(EventAttributes.SERVICE_NAME, str3).addAttribute(EventAttributes.FAILURE_REASON, str2).addAttribute(EventAttributes.CODE, i2 + "").addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, str).addFailureMetric().addMetric(EventMetrics.ITEM_COUNT, Double.valueOf(1.0d)));
        }
    }

    public IRabbitEvent createFirehoseLogUploadEvent() {
        return this.rabbitEventClient.create(EventNames.LOG_FILE_UPLOAD).addAttribute(EventAttributes.SERVICE_NAME, "firehose");
    }

    @VisibleForTesting
    public boolean isFailureOrGranular() {
        return this.logConfig.getMetricsGranularity() == MetricsGranularity.FAILURE_ONLY || isGranular();
    }

    @VisibleForTesting
    public boolean isGranular() {
        return this.logConfig.getMetricsGranularity() == MetricsGranularity.GRANULAR;
    }

    public void recordAppToggledUploadStateEvent(boolean z2) {
        if (isGranular()) {
            this.rabbitEventClient.record(this.rabbitEventClient.create(EventNames.LOG_UPLOAD_TOGGLE_STATE).addAttribute(EventAttributes.STATUS, z2 ? MultiCyclePickupMetricsDelegate.METRICS_DESCRIPTION_TYPE.STARTED : "STOPPED"));
        }
    }

    public void recordFirehoseLogUploadEvent(boolean z2, long j2) {
        IRabbitEvent iRabbitEventCreateFirehoseLogUploadEvent = createFirehoseLogUploadEvent();
        if (z2) {
            iRabbitEventCreateFirehoseLogUploadEvent.addSuccessMetric();
            iRabbitEventCreateFirehoseLogUploadEvent.addMetric(EventMetrics.TX_DATA_USAGE, Long.valueOf(j2));
        } else {
            iRabbitEventCreateFirehoseLogUploadEvent.addFailureMetric();
        }
        this.rabbitEventClient.record(iRabbitEventCreateFirehoseLogUploadEvent);
    }

    public void recordFirehoseLogUploadFailureEvent(int i2, String str, String str2) {
        recordLogUploadFailure(i2, str, str2, LogConstants.FIREHOSE);
    }

    public void recordLogFileArchivedEvent(String str, double d2) {
        if (isGranular()) {
            this.rabbitEventClient.record(this.rabbitEventClient.create(EventNames.LOG_FILE_CREATED).addAttribute(EventAttributes.FILE_NAME, str).addMetric(EventMetrics.ITEM_COUNT, Double.valueOf(1.0d)).addMetric(EventMetrics.FILE_SIZE_BYTES, Double.valueOf(d2)));
        }
    }

    public void recordLogFileDeletionEvent(String str, double d2, String str2, boolean z2) {
        IRabbitEvent iRabbitEventAddAttribute = this.rabbitEventClient.create(EventNames.LOG_FILE_DELETED).addAttribute(EventAttributes.FILE_NAME, str2).addMetric(EventMetrics.ITEM_COUNT, Double.valueOf(1.0d)).addMetric(EventMetrics.FILE_SIZE_BYTES, Double.valueOf(d2)).addAttribute(EventAttributes.REASON_CODE, str);
        if (z2) {
            iRabbitEventAddAttribute.addSuccessMetric();
        } else {
            iRabbitEventAddAttribute.addFailureMetric();
        }
        if ((str.equals(LogConstants.OLD_FILE) || !z2) && isFailureOrGranular()) {
            this.rabbitEventClient.record(iRabbitEventAddAttribute);
        } else if (isGranular()) {
            this.rabbitEventClient.record(iRabbitEventAddAttribute);
        }
    }

    public void recordLoggingSdkMadeApiCall(int i2, String str, String str2) {
        recordLogUploadFailure(i2, str, str2, LogConstants.CLOUD_WATCH);
    }

    public void recordLoggingSdkStartedEvent() {
        if (isGranular()) {
            this.rabbitEventClient.record(this.rabbitEventClient.create(EventNames.LOGGING_SDK_STARTED));
        }
    }

    public void recordLoggingSdkStoppedEvent(String str) {
        if (isFailureOrGranular()) {
            IRabbitEvent iRabbitEventCreate = this.rabbitEventClient.create(EventNames.LOGGING_SDK_STOPPED);
            if (str != null) {
                iRabbitEventCreate.addAttribute(EventAttributes.REASON_CODE, str);
            }
            this.rabbitEventClient.record(iRabbitEventCreate);
        }
    }

    public void recordS3LogUploadFailureEvent(int i2, String str, String str2) {
        recordLogUploadFailure(i2, str, str2, LogConstants.S3);
    }

    public void recordSdkHasCrashedEvent(String str, String str2, String str3) {
        if (isFailureOrGranular()) {
            this.rabbitEventClient.record(this.rabbitEventClient.create(EventNames.LOGGING_SDK_CRASHED).addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, str).addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, str2).addAttribute(EventAttributes.CRASH_UUID, str3));
        }
    }

    public IRabbitEvent startCloudWatchTimerAndCreateEvent(String str) {
        return this.rabbitEventClient.create(EventNames.LOGGING_SDK_MADE_API_CALL).startTimer(EventMetrics.DURATION).addAttribute(EventAttributes.SERVICE_NAME, LogConstants.CLOUD_WATCH).addAttribute(EventAttributes.NETWORK_CALL_URL, str).addAttribute(EventAttributes.AMAZON_REGION_ID, this.logDeviceInfo.getRegion().toString());
    }

    public IRabbitEvent startFirehoseAndCreateEvent(String str) {
        return this.rabbitEventClient.create(EventNames.LOGGING_SDK_MADE_API_CALL).startTimer(EventMetrics.DURATION).addAttribute(EventAttributes.SERVICE_NAME, LogConstants.FIREHOSE).addAttribute(EventAttributes.NETWORK_CALL_URL, str);
    }

    public IRabbitEvent startS3AndCreateEvent(String str) {
        return this.rabbitEventClient.create(EventNames.LOGGING_SDK_MADE_API_CALL).startTimer(EventMetrics.DURATION).addAttribute(EventAttributes.SERVICE_NAME, LogConstants.S3).addAttribute(EventAttributes.NETWORK_CALL_URL, str);
    }

    public IRabbitEvent startTimerForLogUpload(String str) {
        return this.rabbitEventClient.create(EventNames.LOG_FILE_UPLOAD).addAttribute(EventAttributes.FILE_NAME, str).startTimer(EventMetrics.DURATION);
    }

    public void stopTimerAndRecordEvent(IRabbitEvent iRabbitEvent) {
        iRabbitEvent.stopTimer(EventMetrics.DURATION);
        this.rabbitEventClient.record(iRabbitEvent);
    }

    public void stopTimerAndReportCloudWatchLogEvent(IRabbitEvent iRabbitEvent) {
        iRabbitEvent.stopTimer(EventMetrics.DURATION);
        this.rabbitEventClient.record(iRabbitEvent);
    }

    public void stopTimerAndReportEvent(IRabbitEvent iRabbitEvent, int i2, boolean z2, long j2) {
        iRabbitEvent.stopTimer(EventMetrics.DURATION).addAttribute(EventAttributes.CODE, i2 + "").addMetric(EventMetrics.SUCCESS, Double.valueOf(z2 ? 1.0d : 0.0d)).addMetric(EventMetrics.FILE_SIZE_BYTES, Long.valueOf(j2));
        if (!z2 && isFailureOrGranular()) {
            this.rabbitEventClient.record(iRabbitEvent);
        } else if (isGranular()) {
            this.rabbitEventClient.record(iRabbitEvent);
        }
    }

    public void storeUploadInitiatedReason(String str) {
        this.initiatedUploadReasonCache.put(Long.valueOf(Thread.currentThread().getId()), str);
    }

    public void submitEvents() {
        this.rabbitEventClient.submitEvents();
    }
}
