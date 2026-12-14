package com.amazon.rabbit.android.accesspoints.data.lockers;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannableIDWithDimension.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÂ\u0003J\t\u0010\f\u001a\u00020\u0005HÂ\u0003J\t\u0010\r\u001a\u00020\u0005HÂ\u0003J1\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/DimensionsForLocker;", "", "u", "", "h", "", "w", "l", "<init>", "(Ljava/lang/String;DDD)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DimensionsForLocker {
    private final double h;
    private final double l;
    private final String u;
    private final double w;

    public DimensionsForLocker(String u2, double d2, double d3, double d4) {
        Intrinsics.checkNotNullParameter(u2, "u");
        this.u = u2;
        this.h = d2;
        this.w = d3;
        this.l = d4;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final double getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final double getW() {
        return this.w;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final double getL() {
        return this.l;
    }

    public static /* synthetic */ DimensionsForLocker copy$default(DimensionsForLocker dimensionsForLocker, String str, double d2, double d3, double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dimensionsForLocker.u;
        }
        if ((i2 & 2) != 0) {
            d2 = dimensionsForLocker.h;
        }
        if ((i2 & 4) != 0) {
            d3 = dimensionsForLocker.w;
        }
        if ((i2 & 8) != 0) {
            d4 = dimensionsForLocker.l;
        }
        double d5 = d4;
        return dimensionsForLocker.copy(str, d2, d3, d5);
    }

    public final DimensionsForLocker copy(String u2, double h2, double w2, double l2) {
        Intrinsics.checkNotNullParameter(u2, "u");
        return new DimensionsForLocker(u2, h2, w2, l2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DimensionsForLocker)) {
            return false;
        }
        DimensionsForLocker dimensionsForLocker = (DimensionsForLocker) other;
        return Intrinsics.areEqual(this.u, dimensionsForLocker.u) && Double.compare(this.h, dimensionsForLocker.h) == 0 && Double.compare(this.w, dimensionsForLocker.w) == 0 && Double.compare(this.l, dimensionsForLocker.l) == 0;
    }

    public int hashCode() {
        return Double.hashCode(this.l) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.w, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.h, this.u.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.u;
        double d2 = this.h;
        double d3 = this.w;
        double d4 = this.l;
        StringBuilder sb = new StringBuilder("DimensionsForLocker(u=");
        sb.append(str);
        sb.append(", h=");
        sb.append(d2);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", w=", ", l=", sb);
        return zzbe$$ExternalSyntheticOutline0.m(sb, d4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
