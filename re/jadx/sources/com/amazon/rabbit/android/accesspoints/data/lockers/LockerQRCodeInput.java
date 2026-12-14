package com.amazon.rabbit.android.accesspoints.data.lockers;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockerQRCodeInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÂ\u0003J\t\u0010\t\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInput;", "", "header", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInputHeader;", "payload", "Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInputPayload;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInputHeader;Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInputPayload;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockerQRCodeInput {
    private final LockerQRCodeInputHeader header;
    private final LockerQRCodeInputPayload payload;

    public LockerQRCodeInput(LockerQRCodeInputHeader header, LockerQRCodeInputPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.header = header;
        this.payload = payload;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final LockerQRCodeInputHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final LockerQRCodeInputPayload getPayload() {
        return this.payload;
    }

    public static /* synthetic */ LockerQRCodeInput copy$default(LockerQRCodeInput lockerQRCodeInput, LockerQRCodeInputHeader lockerQRCodeInputHeader, LockerQRCodeInputPayload lockerQRCodeInputPayload, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockerQRCodeInputHeader = lockerQRCodeInput.header;
        }
        if ((i2 & 2) != 0) {
            lockerQRCodeInputPayload = lockerQRCodeInput.payload;
        }
        return lockerQRCodeInput.copy(lockerQRCodeInputHeader, lockerQRCodeInputPayload);
    }

    public final LockerQRCodeInput copy(LockerQRCodeInputHeader header, LockerQRCodeInputPayload payload) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new LockerQRCodeInput(header, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockerQRCodeInput)) {
            return false;
        }
        LockerQRCodeInput lockerQRCodeInput = (LockerQRCodeInput) other;
        return Intrinsics.areEqual(this.header, lockerQRCodeInput.header) && Intrinsics.areEqual(this.payload, lockerQRCodeInput.payload);
    }

    public int hashCode() {
        return this.payload.hashCode() + (this.header.hashCode() * 31);
    }

    public String toString() {
        return "LockerQRCodeInput(header=" + this.header + ", payload=" + this.payload + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
