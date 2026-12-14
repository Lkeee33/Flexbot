package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazonaws.Request;
import com.amazonaws.services.cloudwatch.model.AlarmHistoryItem;
import com.amazonaws.util.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
class AlarmHistoryItemStaxMarshaller {
    private static AlarmHistoryItemStaxMarshaller instance;

    public static AlarmHistoryItemStaxMarshaller getInstance() {
        if (instance == null) {
            instance = new AlarmHistoryItemStaxMarshaller();
        }
        return instance;
    }

    public void marshall(AlarmHistoryItem alarmHistoryItem, Request<?> request, String str) {
        if (alarmHistoryItem.getAlarmName() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "AlarmName"), StringUtils.fromString(alarmHistoryItem.getAlarmName()));
        }
        if (alarmHistoryItem.getTimestamp() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "Timestamp"), StringUtils.fromDate(alarmHistoryItem.getTimestamp()));
        }
        if (alarmHistoryItem.getHistoryItemType() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "HistoryItemType"), StringUtils.fromString(alarmHistoryItem.getHistoryItemType()));
        }
        if (alarmHistoryItem.getHistorySummary() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "HistorySummary"), StringUtils.fromString(alarmHistoryItem.getHistorySummary()));
        }
        if (alarmHistoryItem.getHistoryData() != null) {
            request.addParameter(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "HistoryData"), StringUtils.fromString(alarmHistoryItem.getHistoryData()));
        }
    }
}
