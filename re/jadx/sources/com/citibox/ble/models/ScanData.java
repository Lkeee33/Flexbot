package com.citibox.ble.models;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanData.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/citibox/ble/models/ScanData;", "", "rssi", "", "mac", "", "name", "(ILjava/lang/String;Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "getName", "getRssi", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ScanData {
    public final String mac;
    public final String name;
    public final int rssi;

    public ScanData(int i2, String mac, String str) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.rssi = i2;
        this.mac = mac;
        this.name = str;
    }

    public static /* synthetic */ ScanData copy$default(ScanData scanData, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = scanData.rssi;
        }
        if ((i3 & 2) != 0) {
            str = scanData.mac;
        }
        if ((i3 & 4) != 0) {
            str2 = scanData.name;
        }
        return scanData.copy(i2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRssi() {
        return this.rssi;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final ScanData copy(int rssi, String mac, String name) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return new ScanData(rssi, mac, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanData)) {
            return false;
        }
        ScanData scanData = (ScanData) other;
        return this.rssi == scanData.rssi && Intrinsics.areEqual(this.mac, scanData.mac) && Intrinsics.areEqual(this.name, scanData.name);
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRssi() {
        return this.rssi;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(Integer.hashCode(this.rssi) * 31, 31, this.mac);
        String str = this.name;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(ReactInstance$$ExternalSyntheticLambda1.m(this.rssi, "ScanData(rssi=", ", mac=", this.mac, ", name="), this.name, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
