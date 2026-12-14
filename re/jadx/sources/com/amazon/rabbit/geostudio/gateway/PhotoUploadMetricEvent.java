package com.amazon.rabbit.geostudio.gateway;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DsisMediaUploader.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/geostudio/gateway/PhotoUploadMetricEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_ID, "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "<init>", "(Ljava/lang/String;IJLjava/lang/String;)V", "getEventId", "()J", "getEventType", "()Ljava/lang/String;", "UrlsRequested", GuidanceActions.COMPLETED, "UrlsFailed", "PutFailed", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PhotoUploadMetricEvent {
    UrlsRequested(8, "PHOTO_UPLOAD_URLS_REQUESTED"),
    Completed(7, "PHOTO_UPLOAD_COMPLETED"),
    UrlsFailed(9, "PHOTO_UPLOAD_URLS_FAILED"),
    PutFailed(10, "PHOTO_PUT_FAILED");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final long eventId;
    private final String eventType;

    PhotoUploadMetricEvent(long j2, String str) {
        this.eventId = j2;
        this.eventType = str;
    }

    public static EnumEntries<PhotoUploadMetricEvent> getEntries() {
        return $ENTRIES;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final String getEventType() {
        return this.eventType;
    }
}
