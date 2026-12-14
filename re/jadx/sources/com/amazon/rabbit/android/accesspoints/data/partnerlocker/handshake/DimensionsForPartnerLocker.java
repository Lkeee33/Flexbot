package com.amazon.rabbit.android.accesspoints.data.partnerlocker.handshake;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: PartnerLockerQRCodeInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/DimensionsForPartnerLocker;", "", "l", "", "w", "h", "<init>", "(DDD)V", "getL$RabbitAndroidAccessPoints_release", "()D", "getW$RabbitAndroidAccessPoints_release", "getH$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DimensionsForPartnerLocker {
    private final double h;
    private final double l;
    private final double w;

    public DimensionsForPartnerLocker(double d2, double d3, double d4) {
        this.l = d2;
        this.w = d3;
        this.h = d4;
    }

    public static /* synthetic */ DimensionsForPartnerLocker copy$default(DimensionsForPartnerLocker dimensionsForPartnerLocker, double d2, double d3, double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = dimensionsForPartnerLocker.l;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = dimensionsForPartnerLocker.w;
        }
        double d6 = d3;
        if ((i2 & 4) != 0) {
            d4 = dimensionsForPartnerLocker.h;
        }
        return dimensionsForPartnerLocker.copy(d5, d6, d4);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final double getL() {
        return this.l;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final double getW() {
        return this.w;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final double getH() {
        return this.h;
    }

    public final DimensionsForPartnerLocker copy(double l2, double w2, double h2) {
        return new DimensionsForPartnerLocker(l2, w2, h2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DimensionsForPartnerLocker)) {
            return false;
        }
        DimensionsForPartnerLocker dimensionsForPartnerLocker = (DimensionsForPartnerLocker) other;
        return Double.compare(this.l, dimensionsForPartnerLocker.l) == 0 && Double.compare(this.w, dimensionsForPartnerLocker.w) == 0 && Double.compare(this.h, dimensionsForPartnerLocker.h) == 0;
    }

    public final double getH$RabbitAndroidAccessPoints_release() {
        return this.h;
    }

    public final double getL$RabbitAndroidAccessPoints_release() {
        return this.l;
    }

    public final double getW$RabbitAndroidAccessPoints_release() {
        return this.w;
    }

    public int hashCode() {
        return Double.hashCode(this.h) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.w, Double.hashCode(this.l) * 31, 31);
    }

    public String toString() {
        double d2 = this.l;
        double d3 = this.w;
        double d4 = this.h;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "DimensionsForPartnerLocker(l=", ", w=");
        sbM.append(d3);
        return Geocode$$ExternalSyntheticOutline0.m(d4, ", h=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
