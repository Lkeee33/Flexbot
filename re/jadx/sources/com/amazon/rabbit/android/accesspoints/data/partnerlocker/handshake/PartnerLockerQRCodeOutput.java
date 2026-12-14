package com.amazon.rabbit.android.accesspoints.data.partnerlocker.handshake;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartnerLockerQRCodeOutput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutput;", "", "header", "Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutputHeader;", "payload", "Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutputPayload;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutputHeader;Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutputPayload;)V", "getHeader$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutputHeader;", "getPayload$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutputPayload;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartnerLockerQRCodeOutput {
    private final PartnerLockerQRCodeOutputHeader header;
    private final PartnerLockerQRCodeOutputPayload payload;

    public PartnerLockerQRCodeOutput(PartnerLockerQRCodeOutputHeader header, PartnerLockerQRCodeOutputPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.header = header;
        this.payload = payload;
    }

    public static /* synthetic */ PartnerLockerQRCodeOutput copy$default(PartnerLockerQRCodeOutput partnerLockerQRCodeOutput, PartnerLockerQRCodeOutputHeader partnerLockerQRCodeOutputHeader, PartnerLockerQRCodeOutputPayload partnerLockerQRCodeOutputPayload, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            partnerLockerQRCodeOutputHeader = partnerLockerQRCodeOutput.header;
        }
        if ((i2 & 2) != 0) {
            partnerLockerQRCodeOutputPayload = partnerLockerQRCodeOutput.payload;
        }
        return partnerLockerQRCodeOutput.copy(partnerLockerQRCodeOutputHeader, partnerLockerQRCodeOutputPayload);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final PartnerLockerQRCodeOutputHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final PartnerLockerQRCodeOutputPayload getPayload() {
        return this.payload;
    }

    public final PartnerLockerQRCodeOutput copy(PartnerLockerQRCodeOutputHeader header, PartnerLockerQRCodeOutputPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new PartnerLockerQRCodeOutput(header, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerLockerQRCodeOutput)) {
            return false;
        }
        PartnerLockerQRCodeOutput partnerLockerQRCodeOutput = (PartnerLockerQRCodeOutput) other;
        return Intrinsics.areEqual(this.header, partnerLockerQRCodeOutput.header) && Intrinsics.areEqual(this.payload, partnerLockerQRCodeOutput.payload);
    }

    public final PartnerLockerQRCodeOutputHeader getHeader$RabbitAndroidAccessPoints_release() {
        return this.header;
    }

    public final PartnerLockerQRCodeOutputPayload getPayload$RabbitAndroidAccessPoints_release() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode() + (this.header.hashCode() * 31);
    }

    public String toString() {
        return "PartnerLockerQRCodeOutput(header=" + this.header + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
