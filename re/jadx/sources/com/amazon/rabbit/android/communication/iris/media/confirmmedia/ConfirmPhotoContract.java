package com.amazon.rabbit.android.communication.iris.media.confirmmedia;

import a.c$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfirmPhotoContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0013J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/media/confirmmedia/ConfirmPhotoContract;", "", "photoId", "", "photoMetadataId", "retakeCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getPhotoId$RabbitFeedback_Android_release", "()Ljava/lang/String;", "getPhotoMetadataId$RabbitFeedback_Android_release", "getRetakeCount$RabbitFeedback_Android_release", "()I", "component1", "component1$RabbitFeedback_Android_release", "component2", "component2$RabbitFeedback_Android_release", "component3", "component3$RabbitFeedback_Android_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConfirmPhotoContract {
    private final String photoId;
    private final String photoMetadataId;
    private final int retakeCount;

    public ConfirmPhotoContract(String photoId, String photoMetadataId, int i2) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoMetadataId, "photoMetadataId");
        this.photoId = photoId;
        this.photoMetadataId = photoMetadataId;
        this.retakeCount = i2;
    }

    public static /* synthetic */ ConfirmPhotoContract copy$default(ConfirmPhotoContract confirmPhotoContract, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = confirmPhotoContract.photoId;
        }
        if ((i3 & 2) != 0) {
            str2 = confirmPhotoContract.photoMetadataId;
        }
        if ((i3 & 4) != 0) {
            i2 = confirmPhotoContract.retakeCount;
        }
        return confirmPhotoContract.copy(str, str2, i2);
    }

    /* JADX INFO: renamed from: component1$RabbitFeedback_Android_release, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: component2$RabbitFeedback_Android_release, reason: from getter */
    public final String getPhotoMetadataId() {
        return this.photoMetadataId;
    }

    /* JADX INFO: renamed from: component3$RabbitFeedback_Android_release, reason: from getter */
    public final int getRetakeCount() {
        return this.retakeCount;
    }

    public final ConfirmPhotoContract copy(String photoId, String photoMetadataId, int retakeCount) {
        Intrinsics.checkNotNullParameter(photoId, "photoId");
        Intrinsics.checkNotNullParameter(photoMetadataId, "photoMetadataId");
        return new ConfirmPhotoContract(photoId, photoMetadataId, retakeCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmPhotoContract)) {
            return false;
        }
        ConfirmPhotoContract confirmPhotoContract = (ConfirmPhotoContract) other;
        return Intrinsics.areEqual(this.photoId, confirmPhotoContract.photoId) && Intrinsics.areEqual(this.photoMetadataId, confirmPhotoContract.photoMetadataId) && this.retakeCount == confirmPhotoContract.retakeCount;
    }

    public final String getPhotoId$RabbitFeedback_Android_release() {
        return this.photoId;
    }

    public final String getPhotoMetadataId$RabbitFeedback_Android_release() {
        return this.photoMetadataId;
    }

    public final int getRetakeCount$RabbitFeedback_Android_release() {
        return this.retakeCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.retakeCount) + c$$ExternalSyntheticOutline0.m(this.photoId.hashCode() * 31, 31, this.photoMetadataId);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.retakeCount, MetricSchema$$ExternalSyntheticOutline2.m("ConfirmPhotoContract(photoId=", this.photoId, ", photoMetadataId=", this.photoMetadataId, ", retakeCount="));
    }
}
