package com.amazon.geostudio.sdk.media;

import a.F$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaStatus.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/geostudio/sdk/media/MediaStatus;", "", "photoId", "", "state", "Lcom/amazon/geostudio/sdk/media/MediaUploadState;", "attempt", "", "reason", "<init>", "(Ljava/lang/String;Lcom/amazon/geostudio/sdk/media/MediaUploadState;ILjava/lang/String;)V", "getPhotoId", "()Ljava/lang/String;", "getState", "()Lcom/amazon/geostudio/sdk/media/MediaUploadState;", "getAttempt", "()I", "getReason", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MediaStatus {
    private final int attempt;
    private final String photoId;
    private final String reason;
    private final MediaUploadState state;

    public MediaStatus(String photoId, MediaUploadState state, int i2, String str) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.photoId = photoId;
        this.state = state;
        this.attempt = i2;
        this.reason = str;
    }

    public /* synthetic */ MediaStatus(String str, MediaUploadState mediaUploadState, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mediaUploadState, i2, (i3 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ MediaStatus copy$default(MediaStatus mediaStatus, String str, MediaUploadState mediaUploadState, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mediaStatus.photoId;
        }
        if ((i3 & 2) != 0) {
            mediaUploadState = mediaStatus.state;
        }
        if ((i3 & 4) != 0) {
            i2 = mediaStatus.attempt;
        }
        if ((i3 & 8) != 0) {
            str2 = mediaStatus.reason;
        }
        return mediaStatus.copy(str, mediaUploadState, i2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MediaUploadState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAttempt() {
        return this.attempt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final MediaStatus copy(String photoId, MediaUploadState state, int attempt, String reason) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(state, "state");
        return new MediaStatus(photoId, state, attempt, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaStatus)) {
            return false;
        }
        MediaStatus mediaStatus = (MediaStatus) other;
        return Intrinsics.areEqual(this.photoId, mediaStatus.photoId) && this.state == mediaStatus.state && this.attempt == mediaStatus.attempt && Intrinsics.areEqual(this.reason, mediaStatus.reason);
    }

    public final int getAttempt() {
        return this.attempt;
    }

    public final String getPhotoId() {
        return this.photoId;
    }

    public final String getReason() {
        return this.reason;
    }

    public final MediaUploadState getState() {
        return this.state;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.attempt, (this.state.hashCode() + (this.photoId.hashCode() * 31)) * 31, 31);
        String str = this.reason;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "MediaStatus(photoId=" + this.photoId + ", state=" + this.state + ", attempt=" + this.attempt + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
