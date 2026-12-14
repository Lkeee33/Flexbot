package com.amazon.rabbit.android.communication.iris.utils;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.iris.models.MediaType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureMediaLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaTaskResult;", "", "action", "Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaTaskAction;", "mediaId", "", "mediaMetadataId", "mediaType", "Lcom/amazon/rabbit/android/communication/iris/models/MediaType;", "<init>", "(Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaTaskAction;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/MediaType;)V", "getAction", "()Lcom/amazon/rabbit/android/communication/iris/utils/CaptureMediaTaskAction;", "getMediaId", "()Ljava/lang/String;", "getMediaMetadataId", "getMediaType", "()Lcom/amazon/rabbit/android/communication/iris/models/MediaType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CaptureMediaTaskResult {
    private final CaptureMediaTaskAction action;
    private final String mediaId;
    private final String mediaMetadataId;
    private final MediaType mediaType;

    public CaptureMediaTaskResult(CaptureMediaTaskAction action, String mediaId, String mediaMetadataId, MediaType mediaType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(mediaMetadataId, "mediaMetadataId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.action = action;
        this.mediaId = mediaId;
        this.mediaMetadataId = mediaMetadataId;
        this.mediaType = mediaType;
    }

    public /* synthetic */ CaptureMediaTaskResult(CaptureMediaTaskAction captureMediaTaskAction, String str, String str2, MediaType mediaType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(captureMediaTaskAction, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? MediaType.UNKNOWN : mediaType);
    }

    public static /* synthetic */ CaptureMediaTaskResult copy$default(CaptureMediaTaskResult captureMediaTaskResult, CaptureMediaTaskAction captureMediaTaskAction, String str, String str2, MediaType mediaType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            captureMediaTaskAction = captureMediaTaskResult.action;
        }
        if ((i2 & 2) != 0) {
            str = captureMediaTaskResult.mediaId;
        }
        if ((i2 & 4) != 0) {
            str2 = captureMediaTaskResult.mediaMetadataId;
        }
        if ((i2 & 8) != 0) {
            mediaType = captureMediaTaskResult.mediaType;
        }
        return captureMediaTaskResult.copy(captureMediaTaskAction, str, str2, mediaType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CaptureMediaTaskAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMediaMetadataId() {
        return this.mediaMetadataId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final CaptureMediaTaskResult copy(CaptureMediaTaskAction action, String mediaId, String mediaMetadataId, MediaType mediaType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(mediaMetadataId, "mediaMetadataId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        return new CaptureMediaTaskResult(action, mediaId, mediaMetadataId, mediaType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CaptureMediaTaskResult)) {
            return false;
        }
        CaptureMediaTaskResult captureMediaTaskResult = (CaptureMediaTaskResult) other;
        return this.action == captureMediaTaskResult.action && Intrinsics.areEqual(this.mediaId, captureMediaTaskResult.mediaId) && Intrinsics.areEqual(this.mediaMetadataId, captureMediaTaskResult.mediaMetadataId) && this.mediaType == captureMediaTaskResult.mediaType;
    }

    public final CaptureMediaTaskAction getAction() {
        return this.action;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getMediaMetadataId() {
        return this.mediaMetadataId;
    }

    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public int hashCode() {
        return this.mediaType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.action.hashCode() * 31, 31, this.mediaId), 31, this.mediaMetadataId);
    }

    public String toString() {
        return "CaptureMediaTaskResult(action=" + this.action + ", mediaId=" + this.mediaId + ", mediaMetadataId=" + this.mediaMetadataId + ", mediaType=" + this.mediaType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
