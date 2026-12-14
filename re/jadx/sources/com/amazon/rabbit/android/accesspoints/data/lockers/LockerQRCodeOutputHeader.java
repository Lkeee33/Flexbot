package com.amazon.rabbit.android.accesspoints.data.lockers;

import a.F$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockerQRCodeOutput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\bHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeOutputHeader;", "", "version", "", "parts", "", "partNum", "directedID", "", "<init>", "(DIILjava/lang/String;)V", "getParts", "()I", "getPartNum", "getDirectedID", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockerQRCodeOutputHeader {
    private final String directedID;
    private final int partNum;
    private final int parts;
    private final double version;

    public LockerQRCodeOutputHeader(double d2, int i2, int i3, String str) {
        this.version = d2;
        this.parts = i2;
        this.partNum = i3;
        this.directedID = str;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final double getVersion() {
        return this.version;
    }

    public static /* synthetic */ LockerQRCodeOutputHeader copy$default(LockerQRCodeOutputHeader lockerQRCodeOutputHeader, double d2, int i2, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            d2 = lockerQRCodeOutputHeader.version;
        }
        double d3 = d2;
        if ((i4 & 2) != 0) {
            i2 = lockerQRCodeOutputHeader.parts;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = lockerQRCodeOutputHeader.partNum;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            str = lockerQRCodeOutputHeader.directedID;
        }
        return lockerQRCodeOutputHeader.copy(d3, i5, i6, str);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getParts() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPartNum() {
        return this.partNum;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDirectedID() {
        return this.directedID;
    }

    public final LockerQRCodeOutputHeader copy(double version, int parts, int partNum, String directedID) {
        return new LockerQRCodeOutputHeader(version, parts, partNum, directedID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockerQRCodeOutputHeader)) {
            return false;
        }
        LockerQRCodeOutputHeader lockerQRCodeOutputHeader = (LockerQRCodeOutputHeader) other;
        return Double.compare(this.version, lockerQRCodeOutputHeader.version) == 0 && this.parts == lockerQRCodeOutputHeader.parts && this.partNum == lockerQRCodeOutputHeader.partNum && Intrinsics.areEqual(this.directedID, lockerQRCodeOutputHeader.directedID);
    }

    public final String getDirectedID() {
        return this.directedID;
    }

    public final int getPartNum() {
        return this.partNum;
    }

    public final int getParts() {
        return this.parts;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.partNum, F$$ExternalSyntheticOutline0.m(this.parts, Double.hashCode(this.version) * 31, 31), 31);
        String str = this.directedID;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LockerQRCodeOutputHeader(version=" + this.version + ", parts=" + this.parts + ", partNum=" + this.partNum + ", directedID=" + this.directedID + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
