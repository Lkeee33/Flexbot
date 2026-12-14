package com.amazon.rabbit.android.accesspoints.data.lockers;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockerQRCodeOutput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutput;", "", "header", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputHeader;", "payload", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputPayload;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputHeader;Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputPayload;)V", "getHeader", "()Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputHeader;", "getPayload", "()Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputPayload;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockerQRCodeOutput {
    private final LockerQRCodeOutputHeader header;
    private final LockerQRCodeOutputPayload payload;

    public LockerQRCodeOutput(LockerQRCodeOutputHeader header, LockerQRCodeOutputPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.header = header;
        this.payload = payload;
    }

    public static /* synthetic */ LockerQRCodeOutput copy$default(LockerQRCodeOutput lockerQRCodeOutput, LockerQRCodeOutputHeader lockerQRCodeOutputHeader, LockerQRCodeOutputPayload lockerQRCodeOutputPayload, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockerQRCodeOutputHeader = lockerQRCodeOutput.header;
        }
        if ((i2 & 2) != 0) {
            lockerQRCodeOutputPayload = lockerQRCodeOutput.payload;
        }
        return lockerQRCodeOutput.copy(lockerQRCodeOutputHeader, lockerQRCodeOutputPayload);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LockerQRCodeOutputHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LockerQRCodeOutputPayload getPayload() {
        return this.payload;
    }

    public final LockerQRCodeOutput copy(LockerQRCodeOutputHeader header, LockerQRCodeOutputPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new LockerQRCodeOutput(header, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockerQRCodeOutput)) {
            return false;
        }
        LockerQRCodeOutput lockerQRCodeOutput = (LockerQRCodeOutput) other;
        return Intrinsics.areEqual(this.header, lockerQRCodeOutput.header) && Intrinsics.areEqual(this.payload, lockerQRCodeOutput.payload);
    }

    public final LockerQRCodeOutputHeader getHeader() {
        return this.header;
    }

    public final LockerQRCodeOutputPayload getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return this.payload.hashCode() + (this.header.hashCode() * 31);
    }

    public String toString() {
        return "LockerQRCodeOutput(header=" + this.header + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
