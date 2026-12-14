package com.amazon.rabbit.android.accessinformation.distance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import kotlin.Metadata;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DistanceThresholdsProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/distance/DistanceThresholds;", "", "close", "", EzeAPIConstants.KEY_MID, "<init>", "(II)V", "getClose", "()I", "getMid", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DistanceThresholds {
    public static final int $stable = 0;
    private final int close;
    private final int mid;

    public DistanceThresholds(int i2, int i3) {
        this.close = i2;
        this.mid = i3;
    }

    public static /* synthetic */ DistanceThresholds copy$default(DistanceThresholds distanceThresholds, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = distanceThresholds.close;
        }
        if ((i4 & 2) != 0) {
            i3 = distanceThresholds.mid;
        }
        return distanceThresholds.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getClose() {
        return this.close;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMid() {
        return this.mid;
    }

    public final DistanceThresholds copy(int close, int mid) {
        return new DistanceThresholds(close, mid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DistanceThresholds)) {
            return false;
        }
        DistanceThresholds distanceThresholds = (DistanceThresholds) other;
        return this.close == distanceThresholds.close && this.mid == distanceThresholds.mid;
    }

    public final int getClose() {
        return this.close;
    }

    public final int getMid() {
        return this.mid;
    }

    public int hashCode() {
        return Integer.hashCode(this.mid) + (Integer.hashCode(this.close) * 31);
    }

    public String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("DistanceThresholds(close=", this.close, ", mid=", this.mid, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
