package com.amazon.rabbit.android.accesspoints.data.lockers;

import androidx.work.impl.model.Preference$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockerQRCodeOutput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputPayload;", "", "deliveries", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/Deliveries;", "reDeliveryPickups", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/Pickups;", "redirectDeliveries", "returnPickups", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/lockers/Deliveries;Lcom/amazon/rabbit/android/accesspoints/data/lockers/Pickups;Lcom/amazon/rabbit/android/accesspoints/data/lockers/Deliveries;Lcom/amazon/rabbit/android/accesspoints/data/lockers/Pickups;)V", "getDeliveries", "()Lcom/amazon/rabbit/android/accesspoints/data/lockers/Deliveries;", "getReDeliveryPickups", "()Lcom/amazon/rabbit/android/accesspoints/data/lockers/Pickups;", "getRedirectDeliveries", "getReturnPickups", "log", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockerQRCodeOutputPayload {
    private final Deliveries deliveries;
    private final Pickups reDeliveryPickups;
    private final Deliveries redirectDeliveries;
    private final Pickups returnPickups;

    public LockerQRCodeOutputPayload() {
        this(null, null, null, null, 15, null);
    }

    public LockerQRCodeOutputPayload(Deliveries deliveries, Pickups pickups, Deliveries deliveries2, Pickups pickups2) {
        this.deliveries = deliveries;
        this.reDeliveryPickups = pickups;
        this.redirectDeliveries = deliveries2;
        this.returnPickups = pickups2;
    }

    public /* synthetic */ LockerQRCodeOutputPayload(Deliveries deliveries, Pickups pickups, Deliveries deliveries2, Pickups pickups2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : deliveries, (i2 & 2) != 0 ? null : pickups, (i2 & 4) != 0 ? null : deliveries2, (i2 & 8) != 0 ? null : pickups2);
    }

    public static /* synthetic */ LockerQRCodeOutputPayload copy$default(LockerQRCodeOutputPayload lockerQRCodeOutputPayload, Deliveries deliveries, Pickups pickups, Deliveries deliveries2, Pickups pickups2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            deliveries = lockerQRCodeOutputPayload.deliveries;
        }
        if ((i2 & 2) != 0) {
            pickups = lockerQRCodeOutputPayload.reDeliveryPickups;
        }
        if ((i2 & 4) != 0) {
            deliveries2 = lockerQRCodeOutputPayload.redirectDeliveries;
        }
        if ((i2 & 8) != 0) {
            pickups2 = lockerQRCodeOutputPayload.returnPickups;
        }
        return lockerQRCodeOutputPayload.copy(deliveries, pickups, deliveries2, pickups2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Deliveries getDeliveries() {
        return this.deliveries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Pickups getReDeliveryPickups() {
        return this.reDeliveryPickups;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Deliveries getRedirectDeliveries() {
        return this.redirectDeliveries;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Pickups getReturnPickups() {
        return this.returnPickups;
    }

    public final LockerQRCodeOutputPayload copy(Deliveries deliveries, Pickups reDeliveryPickups, Deliveries redirectDeliveries, Pickups returnPickups) {
        return new LockerQRCodeOutputPayload(deliveries, reDeliveryPickups, redirectDeliveries, returnPickups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockerQRCodeOutputPayload)) {
            return false;
        }
        LockerQRCodeOutputPayload lockerQRCodeOutputPayload = (LockerQRCodeOutputPayload) other;
        return Intrinsics.areEqual(this.deliveries, lockerQRCodeOutputPayload.deliveries) && Intrinsics.areEqual(this.reDeliveryPickups, lockerQRCodeOutputPayload.reDeliveryPickups) && Intrinsics.areEqual(this.redirectDeliveries, lockerQRCodeOutputPayload.redirectDeliveries) && Intrinsics.areEqual(this.returnPickups, lockerQRCodeOutputPayload.returnPickups);
    }

    public final Deliveries getDeliveries() {
        return this.deliveries;
    }

    public final Pickups getReDeliveryPickups() {
        return this.reDeliveryPickups;
    }

    public final Deliveries getRedirectDeliveries() {
        return this.redirectDeliveries;
    }

    public final Pickups getReturnPickups() {
        return this.returnPickups;
    }

    public int hashCode() {
        Deliveries deliveries = this.deliveries;
        int iHashCode = (deliveries == null ? 0 : deliveries.hashCode()) * 31;
        Pickups pickups = this.reDeliveryPickups;
        int iHashCode2 = (iHashCode + (pickups == null ? 0 : pickups.hashCode())) * 31;
        Deliveries deliveries2 = this.redirectDeliveries;
        int iHashCode3 = (iHashCode2 + (deliveries2 == null ? 0 : deliveries2.hashCode())) * 31;
        Pickups pickups2 = this.returnPickups;
        return iHashCode3 + (pickups2 != null ? pickups2.hashCode() : 0);
    }

    public final void log() {
        Deliveries deliveries = this.deliveries;
        if (deliveries == null && this.redirectDeliveries == null && this.returnPickups == null && this.reDeliveryPickups == null) {
            RLog.e("LockerQRCodeOutputPayload", "Received a checkout qr code containing no scannable ids", (Throwable) null);
            return;
        }
        if (deliveries != null && deliveries.size$RabbitAndroidAccessPoints_release() > 0) {
            Preference$$ExternalSyntheticOutline0.m("With deliveries ", this.deliveries.log$RabbitAndroidAccessPoints_release(), "LockerQRCodeOutputPayload", null);
        }
        Deliveries deliveries2 = this.redirectDeliveries;
        if (deliveries2 != null && deliveries2.size$RabbitAndroidAccessPoints_release() > 0) {
            Preference$$ExternalSyntheticOutline0.m("With redirects ", this.redirectDeliveries.log$RabbitAndroidAccessPoints_release(), "LockerQRCodeOutputPayload", null);
        }
        Pickups pickups = this.returnPickups;
        if (pickups != null && pickups.size$RabbitAndroidAccessPoints_release() > 0) {
            Preference$$ExternalSyntheticOutline0.m("With returns ", this.returnPickups.log$RabbitAndroidAccessPoints_release(), "LockerQRCodeOutputPayload", null);
        }
        Pickups pickups2 = this.reDeliveryPickups;
        if (pickups2 == null || pickups2.size$RabbitAndroidAccessPoints_release() <= 0) {
            return;
        }
        Preference$$ExternalSyntheticOutline0.m("With pickups ", this.reDeliveryPickups.log$RabbitAndroidAccessPoints_release(), "LockerQRCodeOutputPayload", null);
    }

    public String toString() {
        return "LockerQRCodeOutputPayload(deliveries=" + this.deliveries + ", reDeliveryPickups=" + this.reDeliveryPickups + ", redirectDeliveries=" + this.redirectDeliveries + ", returnPickups=" + this.returnPickups + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
