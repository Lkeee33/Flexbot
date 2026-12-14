package com.amazon.rabbit.android.data.stops.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/StopAttributes;", "", "progressStatus", "Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;", "isSkipped", "", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;Z)V", "getProgressStatus", "()Lcom/amazon/rabbit/android/data/stops/model/StopProgressStatus;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopAttributes {
    private final boolean isSkipped;
    private final StopProgressStatus progressStatus;

    public StopAttributes(StopProgressStatus progressStatus, boolean z2) {
        Intrinsics.checkNotNullParameter(progressStatus, "progressStatus");
        this.progressStatus = progressStatus;
        this.isSkipped = z2;
    }

    public static /* synthetic */ StopAttributes copy$default(StopAttributes stopAttributes, StopProgressStatus stopProgressStatus, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stopProgressStatus = stopAttributes.progressStatus;
        }
        if ((i2 & 2) != 0) {
            z2 = stopAttributes.isSkipped;
        }
        return stopAttributes.copy(stopProgressStatus, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StopProgressStatus getProgressStatus() {
        return this.progressStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSkipped() {
        return this.isSkipped;
    }

    public final StopAttributes copy(StopProgressStatus progressStatus, boolean isSkipped) {
        Intrinsics.checkNotNullParameter(progressStatus, "progressStatus");
        return new StopAttributes(progressStatus, isSkipped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopAttributes)) {
            return false;
        }
        StopAttributes stopAttributes = (StopAttributes) other;
        return this.progressStatus == stopAttributes.progressStatus && this.isSkipped == stopAttributes.isSkipped;
    }

    public final StopProgressStatus getProgressStatus() {
        return this.progressStatus;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSkipped) + (this.progressStatus.hashCode() * 31);
    }

    public final boolean isSkipped() {
        return this.isSkipped;
    }

    public String toString() {
        return "StopAttributes(progressStatus=" + this.progressStatus + ", isSkipped=" + this.isSkipped + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
