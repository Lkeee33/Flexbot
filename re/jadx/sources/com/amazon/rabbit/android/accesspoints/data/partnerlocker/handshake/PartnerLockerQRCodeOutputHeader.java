package com.amazon.rabbit.android.accesspoints.data.partnerlocker.handshake;

import a.F$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartnerLockerQRCodeOutput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0019J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeOutputHeader;", "", "version", "", "parts", "", "partNum", "directedID", "", "<init>", "(DIILjava/lang/String;)V", "getVersion$RabbitAndroidAccessPoints_release", "()D", "getParts$RabbitAndroidAccessPoints_release", "()I", "getPartNum$RabbitAndroidAccessPoints_release", "getDirectedID$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartnerLockerQRCodeOutputHeader {
    private final String directedID;
    private final int partNum;
    private final int parts;
    private final double version;

    public PartnerLockerQRCodeOutputHeader(double d2, int i2, int i3, String directedID) {
        Intrinsics.checkNotNullParameter(directedID, "directedID");
        this.version = d2;
        this.parts = i2;
        this.partNum = i3;
        this.directedID = directedID;
    }

    public static /* synthetic */ PartnerLockerQRCodeOutputHeader copy$default(PartnerLockerQRCodeOutputHeader partnerLockerQRCodeOutputHeader, double d2, int i2, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            d2 = partnerLockerQRCodeOutputHeader.version;
        }
        double d3 = d2;
        if ((i4 & 2) != 0) {
            i2 = partnerLockerQRCodeOutputHeader.parts;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = partnerLockerQRCodeOutputHeader.partNum;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            str = partnerLockerQRCodeOutputHeader.directedID;
        }
        return partnerLockerQRCodeOutputHeader.copy(d3, i5, i6, str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final double getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getParts() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getPartNum() {
        return this.partNum;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getDirectedID() {
        return this.directedID;
    }

    public final PartnerLockerQRCodeOutputHeader copy(double version, int parts, int partNum, String directedID) {
        Intrinsics.checkNotNullParameter(directedID, "directedID");
        return new PartnerLockerQRCodeOutputHeader(version, parts, partNum, directedID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerLockerQRCodeOutputHeader)) {
            return false;
        }
        PartnerLockerQRCodeOutputHeader partnerLockerQRCodeOutputHeader = (PartnerLockerQRCodeOutputHeader) other;
        return Double.compare(this.version, partnerLockerQRCodeOutputHeader.version) == 0 && this.parts == partnerLockerQRCodeOutputHeader.parts && this.partNum == partnerLockerQRCodeOutputHeader.partNum && Intrinsics.areEqual(this.directedID, partnerLockerQRCodeOutputHeader.directedID);
    }

    public final String getDirectedID$RabbitAndroidAccessPoints_release() {
        return this.directedID;
    }

    public final int getPartNum$RabbitAndroidAccessPoints_release() {
        return this.partNum;
    }

    public final int getParts$RabbitAndroidAccessPoints_release() {
        return this.parts;
    }

    public final double getVersion$RabbitAndroidAccessPoints_release() {
        return this.version;
    }

    public int hashCode() {
        return this.directedID.hashCode() + F$$ExternalSyntheticOutline0.m(this.partNum, F$$ExternalSyntheticOutline0.m(this.parts, Double.hashCode(this.version) * 31, 31), 31);
    }

    public String toString() {
        return "PartnerLockerQRCodeOutputHeader(version=" + this.version + ", parts=" + this.parts + ", partNum=" + this.partNum + ", directedID=" + this.directedID + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
