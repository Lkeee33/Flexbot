package com.amazon.rabbit.android.accesspoints.data.partnerlocker.handshake;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartnerLockerQRCodeInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0017J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerDelivery;", "", "id", "", "n", "u", "dim", "Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/DimensionsForPartnerLocker;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/DimensionsForPartnerLocker;)V", "getId$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getN$RabbitAndroidAccessPoints_release", "getU$RabbitAndroidAccessPoints_release", "getDim$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/DimensionsForPartnerLocker;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartnerLockerDelivery {
    private final DimensionsForPartnerLocker dim;
    private final String id;
    private final String n;
    private final String u;

    public PartnerLockerDelivery(String id, String n2, String u2, DimensionsForPartnerLocker dim) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(n2, "n");
        Intrinsics.checkNotNullParameter(u2, "u");
        Intrinsics.checkNotNullParameter(dim, "dim");
        this.id = id;
        this.n = n2;
        this.u = u2;
        this.dim = dim;
    }

    public static /* synthetic */ PartnerLockerDelivery copy$default(PartnerLockerDelivery partnerLockerDelivery, String str, String str2, String str3, DimensionsForPartnerLocker dimensionsForPartnerLocker, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = partnerLockerDelivery.id;
        }
        if ((i2 & 2) != 0) {
            str2 = partnerLockerDelivery.n;
        }
        if ((i2 & 4) != 0) {
            str3 = partnerLockerDelivery.u;
        }
        if ((i2 & 8) != 0) {
            dimensionsForPartnerLocker = partnerLockerDelivery.dim;
        }
        return partnerLockerDelivery.copy(str, str2, str3, dimensionsForPartnerLocker);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final DimensionsForPartnerLocker getDim() {
        return this.dim;
    }

    public final PartnerLockerDelivery copy(String id, String n2, String u2, DimensionsForPartnerLocker dim) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(n2, "n");
        Intrinsics.checkNotNullParameter(u2, "u");
        Intrinsics.checkNotNullParameter(dim, "dim");
        return new PartnerLockerDelivery(id, n2, u2, dim);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerLockerDelivery)) {
            return false;
        }
        PartnerLockerDelivery partnerLockerDelivery = (PartnerLockerDelivery) other;
        return Intrinsics.areEqual(this.id, partnerLockerDelivery.id) && Intrinsics.areEqual(this.n, partnerLockerDelivery.n) && Intrinsics.areEqual(this.u, partnerLockerDelivery.u) && Intrinsics.areEqual(this.dim, partnerLockerDelivery.dim);
    }

    public final DimensionsForPartnerLocker getDim$RabbitAndroidAccessPoints_release() {
        return this.dim;
    }

    public final String getId$RabbitAndroidAccessPoints_release() {
        return this.id;
    }

    public final String getN$RabbitAndroidAccessPoints_release() {
        return this.n;
    }

    public final String getU$RabbitAndroidAccessPoints_release() {
        return this.u;
    }

    public int hashCode() {
        return this.dim.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.n), 31, this.u);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.n;
        String str3 = this.u;
        DimensionsForPartnerLocker dimensionsForPartnerLocker = this.dim;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PartnerLockerDelivery(id=", str, ", n=", str2, ", u=");
        sbM.append(str3);
        sbM.append(", dim=");
        sbM.append(dimensionsForPartnerLocker);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
