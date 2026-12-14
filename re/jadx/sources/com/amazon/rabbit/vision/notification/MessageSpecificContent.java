package com.amazon.rabbit.vision.notification;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.vision.model.RecordingTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordingPushNotificationHandler.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/vision/notification/MessageSpecificContent;", "", "requestorId", "", "recordingTasks", "", "Lcom/amazon/rabbit/vision/model/RecordingTask;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getRequestorId", "()Ljava/lang/String;", "getRecordingTasks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MessageSpecificContent {
    private final List<RecordingTask> recordingTasks;
    private final String requestorId;

    public MessageSpecificContent(String requestorId, List<RecordingTask> recordingTasks) {
        Intrinsics.checkNotNullParameter(requestorId, "requestorId");
        Intrinsics.checkNotNullParameter(recordingTasks, "recordingTasks");
        this.requestorId = requestorId;
        this.recordingTasks = recordingTasks;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MessageSpecificContent copy$default(MessageSpecificContent messageSpecificContent, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = messageSpecificContent.requestorId;
        }
        if ((i2 & 2) != 0) {
            list = messageSpecificContent.recordingTasks;
        }
        return messageSpecificContent.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestorId() {
        return this.requestorId;
    }

    public final List<RecordingTask> component2() {
        return this.recordingTasks;
    }

    public final MessageSpecificContent copy(String requestorId, List<RecordingTask> recordingTasks) {
        Intrinsics.checkNotNullParameter(requestorId, "requestorId");
        Intrinsics.checkNotNullParameter(recordingTasks, "recordingTasks");
        return new MessageSpecificContent(requestorId, recordingTasks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageSpecificContent)) {
            return false;
        }
        MessageSpecificContent messageSpecificContent = (MessageSpecificContent) other;
        return Intrinsics.areEqual(this.requestorId, messageSpecificContent.requestorId) && Intrinsics.areEqual(this.recordingTasks, messageSpecificContent.recordingTasks);
    }

    public final List<RecordingTask> getRecordingTasks() {
        return this.recordingTasks;
    }

    public final String getRequestorId() {
        return this.requestorId;
    }

    public int hashCode() {
        return this.recordingTasks.hashCode() + (this.requestorId.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("MessageSpecificContent(requestorId=", this.requestorId, ", recordingTasks=", CrashDetailKeys.CLOSED_PARENTHESIS, this.recordingTasks);
    }
}
