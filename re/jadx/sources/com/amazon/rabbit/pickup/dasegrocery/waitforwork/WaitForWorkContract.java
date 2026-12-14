package com.amazon.rabbit.pickup.dasegrocery.waitforwork;

import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitForWorkContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkContract;", "", "stationName", "", "stationAddress", "shouldHideEndWorkButton", "", "landmark", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getStationName", "()Ljava/lang/String;", "getStationAddress", "getShouldHideEndWorkButton", "()Z", "getLandmark", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WaitForWorkContract {
    private final String landmark;
    private final boolean shouldHideEndWorkButton;
    private final String stationAddress;
    private final String stationName;

    public WaitForWorkContract(String stationName, String stationAddress, boolean z2, String landmark) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        Intrinsics.checkNotNullParameter(stationAddress, "stationAddress");
        Intrinsics.checkNotNullParameter(landmark, "landmark");
        this.stationName = stationName;
        this.stationAddress = stationAddress;
        this.shouldHideEndWorkButton = z2;
        this.landmark = landmark;
    }

    public static /* synthetic */ WaitForWorkContract copy$default(WaitForWorkContract waitForWorkContract, String str, String str2, boolean z2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = waitForWorkContract.stationName;
        }
        if ((i2 & 2) != 0) {
            str2 = waitForWorkContract.stationAddress;
        }
        if ((i2 & 4) != 0) {
            z2 = waitForWorkContract.shouldHideEndWorkButton;
        }
        if ((i2 & 8) != 0) {
            str3 = waitForWorkContract.landmark;
        }
        return waitForWorkContract.copy(str, str2, z2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStationAddress() {
        return this.stationAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShouldHideEndWorkButton() {
        return this.shouldHideEndWorkButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLandmark() {
        return this.landmark;
    }

    public final WaitForWorkContract copy(String stationName, String stationAddress, boolean shouldHideEndWorkButton, String landmark) {
        Intrinsics.checkNotNullParameter(stationName, "stationName");
        Intrinsics.checkNotNullParameter(stationAddress, "stationAddress");
        Intrinsics.checkNotNullParameter(landmark, "landmark");
        return new WaitForWorkContract(stationName, stationAddress, shouldHideEndWorkButton, landmark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitForWorkContract)) {
            return false;
        }
        WaitForWorkContract waitForWorkContract = (WaitForWorkContract) other;
        return Intrinsics.areEqual(this.stationName, waitForWorkContract.stationName) && Intrinsics.areEqual(this.stationAddress, waitForWorkContract.stationAddress) && this.shouldHideEndWorkButton == waitForWorkContract.shouldHideEndWorkButton && Intrinsics.areEqual(this.landmark, waitForWorkContract.landmark);
    }

    public final String getLandmark() {
        return this.landmark;
    }

    public final boolean getShouldHideEndWorkButton() {
        return this.shouldHideEndWorkButton;
    }

    public final String getStationAddress() {
        return this.stationAddress;
    }

    public final String getStationName() {
        return this.stationName;
    }

    public int hashCode() {
        return this.landmark.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stationName.hashCode() * 31, 31, this.stationAddress), 31, this.shouldHideEndWorkButton);
    }

    public String toString() {
        String str = this.stationName;
        String str2 = this.stationAddress;
        return L$$ExternalSyntheticOutline0.m(", landmark=", this.landmark, CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("WaitForWorkContract(stationName=", str, ", stationAddress=", str2, ", shouldHideEndWorkButton="), this.shouldHideEndWorkButton);
    }
}
