package com.iloq.lock.communication.sdk.api.data;

import a.F$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public final class NfcDeviceInfo {
    public final NfcDeviceType deviceType;
    public final NfcProgrammingState programmedState;
    public final String serialNumber;
    public final long swVersion;

    public NfcDeviceInfo(NfcDeviceType nfcDeviceType, String str, long j2, NfcProgrammingState nfcProgrammingState) {
        Intrinsics.checkNotNullParameter(nfcDeviceType, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(nfcProgrammingState, "");
        this.deviceType = nfcDeviceType;
        this.serialNumber = str;
        this.swVersion = j2;
        this.programmedState = nfcProgrammingState;
    }

    public static NfcDeviceInfo copy$default(NfcDeviceInfo nfcDeviceInfo, NfcDeviceType nfcDeviceType, String str, long j2, NfcProgrammingState nfcProgrammingState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nfcDeviceType = nfcDeviceInfo.deviceType;
        }
        if ((i2 & 2) != 0) {
            str = nfcDeviceInfo.serialNumber;
        }
        if ((i2 & 4) != 0) {
            j2 = nfcDeviceInfo.swVersion;
        }
        if ((i2 & 8) != 0) {
            nfcProgrammingState = nfcDeviceInfo.programmedState;
        }
        NfcProgrammingState nfcProgrammingState2 = nfcProgrammingState;
        nfcDeviceInfo.getClass();
        Intrinsics.checkNotNullParameter(nfcDeviceType, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(nfcProgrammingState2, "");
        long j3 = j2;
        return new NfcDeviceInfo(nfcDeviceType, str, j3, nfcProgrammingState2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NfcDeviceInfo)) {
            return false;
        }
        NfcDeviceInfo nfcDeviceInfo = (NfcDeviceInfo) obj;
        return this.deviceType == nfcDeviceInfo.deviceType && Intrinsics.areEqual(this.serialNumber, nfcDeviceInfo.serialNumber) && this.swVersion == nfcDeviceInfo.swVersion && this.programmedState == nfcDeviceInfo.programmedState;
    }

    public final int hashCode() {
        return this.programmedState.hashCode() + F$$ExternalSyntheticOutline1.m((this.serialNumber.hashCode() + (this.deviceType.hashCode() * 31)) * 31, 31, this.swVersion);
    }

    public final String toString() {
        return "NfcDeviceInfo(deviceType=" + this.deviceType + ", serialNumber=" + this.serialNumber + ", swVersion=" + this.swVersion + ", programmedState=" + this.programmedState + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
