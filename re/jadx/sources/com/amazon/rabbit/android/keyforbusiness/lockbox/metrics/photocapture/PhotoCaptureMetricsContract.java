package com.amazon.rabbit.android.keyforbusiness.lockbox.metrics.photocapture;

import a.B$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.LockboxDeliveryBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoCaptureMetricsContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/photocapture/PhotoCaptureMetricsContract;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/photocapture/EventType;", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "", "lockboxDeliveryBundle", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/photocapture/EventType;Ljava/util/List;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;)V", "getEventType", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/photocapture/EventType;", "getScannableIds", "()Ljava/util/List;", "getLockboxDeliveryBundle", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoCaptureMetricsContract {
    public static final int $stable = 8;
    private final EventType eventType;
    private final LockboxDeliveryBundle lockboxDeliveryBundle;
    private final List<String> scannableIds;

    public PhotoCaptureMetricsContract(EventType eventType, List<String> scannableIds, LockboxDeliveryBundle lockboxDeliveryBundle) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        this.eventType = eventType;
        this.scannableIds = scannableIds;
        this.lockboxDeliveryBundle = lockboxDeliveryBundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoCaptureMetricsContract copy$default(PhotoCaptureMetricsContract photoCaptureMetricsContract, EventType eventType, List list, LockboxDeliveryBundle lockboxDeliveryBundle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eventType = photoCaptureMetricsContract.eventType;
        }
        if ((i2 & 2) != 0) {
            list = photoCaptureMetricsContract.scannableIds;
        }
        if ((i2 & 4) != 0) {
            lockboxDeliveryBundle = photoCaptureMetricsContract.lockboxDeliveryBundle;
        }
        return photoCaptureMetricsContract.copy(eventType, list, lockboxDeliveryBundle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EventType getEventType() {
        return this.eventType;
    }

    public final List<String> component2() {
        return this.scannableIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public final PhotoCaptureMetricsContract copy(EventType eventType, List<String> scannableIds, LockboxDeliveryBundle lockboxDeliveryBundle) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        return new PhotoCaptureMetricsContract(eventType, scannableIds, lockboxDeliveryBundle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoCaptureMetricsContract)) {
            return false;
        }
        PhotoCaptureMetricsContract photoCaptureMetricsContract = (PhotoCaptureMetricsContract) other;
        return this.eventType == photoCaptureMetricsContract.eventType && Intrinsics.areEqual(this.scannableIds, photoCaptureMetricsContract.scannableIds) && Intrinsics.areEqual(this.lockboxDeliveryBundle, photoCaptureMetricsContract.lockboxDeliveryBundle);
    }

    public final EventType getEventType() {
        return this.eventType;
    }

    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public int hashCode() {
        return this.lockboxDeliveryBundle.hashCode() + B$$ExternalSyntheticOutline0.m(this.eventType.hashCode() * 31, 31, this.scannableIds);
    }

    public String toString() {
        return "PhotoCaptureMetricsContract(eventType=" + this.eventType + ", scannableIds=" + this.scannableIds + ", lockboxDeliveryBundle=" + this.lockboxDeliveryBundle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
