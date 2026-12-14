package com.amazon.rabbit.android.pod.showphotocaptureftux;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowPhotoCaptureFTUXContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/pod/showphotocaptureftux/ShowPhotoCaptureFTUXContract;", "", "photoCaptureFTUXType", "Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXType;", "stopId", "", "<init>", "(Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXType;Ljava/lang/String;)V", "getPhotoCaptureFTUXType$RabbitAndroidStandardDelivery_release", "()Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXType;", "getStopId$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowPhotoCaptureFTUXContract {
    private final PhotoCaptureFTUXType photoCaptureFTUXType;
    private final String stopId;

    public ShowPhotoCaptureFTUXContract(PhotoCaptureFTUXType photoCaptureFTUXType, String stopId) {
        Intrinsics.checkNotNullParameter(photoCaptureFTUXType, "photoCaptureFTUXType");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.photoCaptureFTUXType = photoCaptureFTUXType;
        this.stopId = stopId;
    }

    public static /* synthetic */ ShowPhotoCaptureFTUXContract copy$default(ShowPhotoCaptureFTUXContract showPhotoCaptureFTUXContract, PhotoCaptureFTUXType photoCaptureFTUXType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            photoCaptureFTUXType = showPhotoCaptureFTUXContract.photoCaptureFTUXType;
        }
        if ((i2 & 2) != 0) {
            str = showPhotoCaptureFTUXContract.stopId;
        }
        return showPhotoCaptureFTUXContract.copy(photoCaptureFTUXType, str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final PhotoCaptureFTUXType getPhotoCaptureFTUXType() {
        return this.photoCaptureFTUXType;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final ShowPhotoCaptureFTUXContract copy(PhotoCaptureFTUXType photoCaptureFTUXType, String stopId) {
        Intrinsics.checkNotNullParameter(photoCaptureFTUXType, "photoCaptureFTUXType");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new ShowPhotoCaptureFTUXContract(photoCaptureFTUXType, stopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowPhotoCaptureFTUXContract)) {
            return false;
        }
        ShowPhotoCaptureFTUXContract showPhotoCaptureFTUXContract = (ShowPhotoCaptureFTUXContract) other;
        return this.photoCaptureFTUXType == showPhotoCaptureFTUXContract.photoCaptureFTUXType && Intrinsics.areEqual(this.stopId, showPhotoCaptureFTUXContract.stopId);
    }

    public final PhotoCaptureFTUXType getPhotoCaptureFTUXType$RabbitAndroidStandardDelivery_release() {
        return this.photoCaptureFTUXType;
    }

    public final String getStopId$RabbitAndroidStandardDelivery_release() {
        return this.stopId;
    }

    public int hashCode() {
        return this.stopId.hashCode() + (this.photoCaptureFTUXType.hashCode() * 31);
    }

    public String toString() {
        return "ShowPhotoCaptureFTUXContract(photoCaptureFTUXType=" + this.photoCaptureFTUXType + ", stopId=" + this.stopId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
