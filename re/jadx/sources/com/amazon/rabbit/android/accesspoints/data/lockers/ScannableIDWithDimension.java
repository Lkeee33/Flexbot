package com.amazon.rabbit.android.accesspoints.data.lockers;

import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannableIDWithDimension.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/ScannableIDWithDimension;", "", EzeAPIConstants.KEY_TID, "", "dim", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/DimensionsForLocker;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/accesspoints/data/lockers/DimensionsForLocker;)V", "getTid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannableIDWithDimension {
    private final DimensionsForLocker dim;
    private final String tid;

    public ScannableIDWithDimension(@VisibleForTesting String tid, DimensionsForLocker dimensionsForLocker) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        this.tid = tid;
        this.dim = dimensionsForLocker;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final DimensionsForLocker getDim() {
        return this.dim;
    }

    public static /* synthetic */ ScannableIDWithDimension copy$default(ScannableIDWithDimension scannableIDWithDimension, String str, DimensionsForLocker dimensionsForLocker, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scannableIDWithDimension.tid;
        }
        if ((i2 & 2) != 0) {
            dimensionsForLocker = scannableIDWithDimension.dim;
        }
        return scannableIDWithDimension.copy(str, dimensionsForLocker);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    public final ScannableIDWithDimension copy(@VisibleForTesting String tid, DimensionsForLocker dim) {
        Intrinsics.checkNotNullParameter(tid, "tid");
        return new ScannableIDWithDimension(tid, dim);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannableIDWithDimension)) {
            return false;
        }
        ScannableIDWithDimension scannableIDWithDimension = (ScannableIDWithDimension) other;
        return Intrinsics.areEqual(this.tid, scannableIDWithDimension.tid) && Intrinsics.areEqual(this.dim, scannableIDWithDimension.dim);
    }

    public final String getTid() {
        return this.tid;
    }

    public int hashCode() {
        int iHashCode = this.tid.hashCode() * 31;
        DimensionsForLocker dimensionsForLocker = this.dim;
        return iHashCode + (dimensionsForLocker == null ? 0 : dimensionsForLocker.hashCode());
    }

    public String toString() {
        return "ScannableIDWithDimension(tid=" + this.tid + ", dim=" + this.dim + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
