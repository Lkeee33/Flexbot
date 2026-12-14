package com.amazon.rabbit.android.accesspoints.data.partnerlocker.handshake;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartnerLockerQRCodeInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u0019\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeInputPayload;", "", "deliveries", "", "Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerDelivery;", "<init>", "(Ljava/util/List;)V", "getDeliveries$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "setDeliveries$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartnerLockerQRCodeInputPayload {
    private List<PartnerLockerDelivery> deliveries;

    public PartnerLockerQRCodeInputPayload(List<PartnerLockerDelivery> deliveries) {
        Intrinsics.checkNotNullParameter(deliveries, "deliveries");
        this.deliveries = deliveries;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartnerLockerQRCodeInputPayload copy$default(PartnerLockerQRCodeInputPayload partnerLockerQRCodeInputPayload, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = partnerLockerQRCodeInputPayload.deliveries;
        }
        return partnerLockerQRCodeInputPayload.copy(list);
    }

    public final List<PartnerLockerDelivery> component1$RabbitAndroidAccessPoints_release() {
        return this.deliveries;
    }

    public final PartnerLockerQRCodeInputPayload copy(List<PartnerLockerDelivery> deliveries) {
        Intrinsics.checkNotNullParameter(deliveries, "deliveries");
        return new PartnerLockerQRCodeInputPayload(deliveries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartnerLockerQRCodeInputPayload) && Intrinsics.areEqual(this.deliveries, ((PartnerLockerQRCodeInputPayload) other).deliveries);
    }

    public final List<PartnerLockerDelivery> getDeliveries$RabbitAndroidAccessPoints_release() {
        return this.deliveries;
    }

    public int hashCode() {
        return this.deliveries.hashCode();
    }

    public final void setDeliveries$RabbitAndroidAccessPoints_release(List<PartnerLockerDelivery> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deliveries = list;
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("PartnerLockerQRCodeInputPayload(deliveries=", CrashDetailKeys.CLOSED_PARENTHESIS, this.deliveries);
    }
}
