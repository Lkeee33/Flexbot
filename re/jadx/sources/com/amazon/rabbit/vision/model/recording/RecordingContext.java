package com.amazon.rabbit.vision.model.recording;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.vision.model.RecordingRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordingSession.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/vision/model/recording/RecordingContext;", "", "taskId", "", "recordingEntry", "Lcom/amazon/rabbit/vision/model/recording/RecordingEntry;", "recordingSession", "Lcom/amazon/rabbit/vision/model/recording/RecordingSession;", "recordingRequest", "Lcom/amazon/rabbit/vision/model/RecordingRequest;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/vision/model/recording/RecordingEntry;Lcom/amazon/rabbit/vision/model/recording/RecordingSession;Lcom/amazon/rabbit/vision/model/RecordingRequest;)V", "getTaskId", "()Ljava/lang/String;", "getRecordingEntry", "()Lcom/amazon/rabbit/vision/model/recording/RecordingEntry;", "getRecordingSession", "()Lcom/amazon/rabbit/vision/model/recording/RecordingSession;", "getRecordingRequest", "()Lcom/amazon/rabbit/vision/model/RecordingRequest;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordingContext {
    private final RecordingEntry recordingEntry;
    private final RecordingRequest recordingRequest;
    private final RecordingSession recordingSession;
    private final String taskId;

    public RecordingContext(String taskId, RecordingEntry recordingEntry, RecordingSession recordingSession, RecordingRequest recordingRequest) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(recordingEntry, "recordingEntry");
        Intrinsics.checkNotNullParameter(recordingSession, "recordingSession");
        Intrinsics.checkNotNullParameter(recordingRequest, "recordingRequest");
        this.taskId = taskId;
        this.recordingEntry = recordingEntry;
        this.recordingSession = recordingSession;
        this.recordingRequest = recordingRequest;
    }

    public static /* synthetic */ RecordingContext copy$default(RecordingContext recordingContext, String str, RecordingEntry recordingEntry, RecordingSession recordingSession, RecordingRequest recordingRequest, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recordingContext.taskId;
        }
        if ((i2 & 2) != 0) {
            recordingEntry = recordingContext.recordingEntry;
        }
        if ((i2 & 4) != 0) {
            recordingSession = recordingContext.recordingSession;
        }
        if ((i2 & 8) != 0) {
            recordingRequest = recordingContext.recordingRequest;
        }
        return recordingContext.copy(str, recordingEntry, recordingSession, recordingRequest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RecordingEntry getRecordingEntry() {
        return this.recordingEntry;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RecordingSession getRecordingSession() {
        return this.recordingSession;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RecordingRequest getRecordingRequest() {
        return this.recordingRequest;
    }

    public final RecordingContext copy(String taskId, RecordingEntry recordingEntry, RecordingSession recordingSession, RecordingRequest recordingRequest) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(recordingEntry, "recordingEntry");
        Intrinsics.checkNotNullParameter(recordingSession, "recordingSession");
        Intrinsics.checkNotNullParameter(recordingRequest, "recordingRequest");
        return new RecordingContext(taskId, recordingEntry, recordingSession, recordingRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordingContext)) {
            return false;
        }
        RecordingContext recordingContext = (RecordingContext) other;
        return Intrinsics.areEqual(this.taskId, recordingContext.taskId) && Intrinsics.areEqual(this.recordingEntry, recordingContext.recordingEntry) && Intrinsics.areEqual(this.recordingSession, recordingContext.recordingSession) && Intrinsics.areEqual(this.recordingRequest, recordingContext.recordingRequest);
    }

    public final RecordingEntry getRecordingEntry() {
        return this.recordingEntry;
    }

    public final RecordingRequest getRecordingRequest() {
        return this.recordingRequest;
    }

    public final RecordingSession getRecordingSession() {
        return this.recordingSession;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        return this.recordingRequest.hashCode() + ((this.recordingSession.hashCode() + ((this.recordingEntry.hashCode() + (this.taskId.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "RecordingContext(taskId=" + this.taskId + ", recordingEntry=" + this.recordingEntry + ", recordingSession=" + this.recordingSession + ", recordingRequest=" + this.recordingRequest + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
