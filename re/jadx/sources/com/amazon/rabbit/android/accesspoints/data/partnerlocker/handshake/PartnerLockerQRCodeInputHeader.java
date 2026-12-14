package com.amazon.rabbit.android.accesspoints.data.partnerlocker.handshake;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartnerLockerQRCodeInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020\bHÀ\u0003¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b#J\u000e\u0010$\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b)JY\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\bHÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\n\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u000b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0014\u0010\f\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u00060"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/partnerlocker/handshake/PartnerLockerQRCodeInputHeader;", "", "locale", "", "dimUnit", "version", "", "parts", "", "partNum", "kioskId", FeedbackDaoConstants.COL_ACCESS_CODE, "directedID", "<init>", "(Ljava/lang/String;Ljava/lang/String;DIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocale$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getDimUnit$RabbitAndroidAccessPoints_release", "getVersion$RabbitAndroidAccessPoints_release", "()D", "getParts$RabbitAndroidAccessPoints_release", "()I", "getPartNum$RabbitAndroidAccessPoints_release", "getKioskId$RabbitAndroidAccessPoints_release", "getAccessCode$RabbitAndroidAccessPoints_release", "getDirectedID$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "component5", "component5$RabbitAndroidAccessPoints_release", "component6", "component6$RabbitAndroidAccessPoints_release", "component7", "component7$RabbitAndroidAccessPoints_release", "component8", "component8$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartnerLockerQRCodeInputHeader {
    private final String accessCode;
    private final String dimUnit;
    private final String directedID;
    private final String kioskId;
    private final String locale;
    private final int partNum;
    private final int parts;
    private final double version;

    public PartnerLockerQRCodeInputHeader(String locale, String dimUnit, double d2, int i2, int i3, String kioskId, String accessCode, String directedID) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(dimUnit, "dimUnit");
        Intrinsics.checkNotNullParameter(kioskId, "kioskId");
        Intrinsics.checkNotNullParameter(accessCode, "accessCode");
        Intrinsics.checkNotNullParameter(directedID, "directedID");
        this.locale = locale;
        this.dimUnit = dimUnit;
        this.version = d2;
        this.parts = i2;
        this.partNum = i3;
        this.kioskId = kioskId;
        this.accessCode = accessCode;
        this.directedID = directedID;
    }

    public static /* synthetic */ PartnerLockerQRCodeInputHeader copy$default(PartnerLockerQRCodeInputHeader partnerLockerQRCodeInputHeader, String str, String str2, double d2, int i2, int i3, String str3, String str4, String str5, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = partnerLockerQRCodeInputHeader.locale;
        }
        if ((i4 & 2) != 0) {
            str2 = partnerLockerQRCodeInputHeader.dimUnit;
        }
        if ((i4 & 4) != 0) {
            d2 = partnerLockerQRCodeInputHeader.version;
        }
        if ((i4 & 8) != 0) {
            i2 = partnerLockerQRCodeInputHeader.parts;
        }
        if ((i4 & 16) != 0) {
            i3 = partnerLockerQRCodeInputHeader.partNum;
        }
        if ((i4 & 32) != 0) {
            str3 = partnerLockerQRCodeInputHeader.kioskId;
        }
        if ((i4 & 64) != 0) {
            str4 = partnerLockerQRCodeInputHeader.accessCode;
        }
        if ((i4 & 128) != 0) {
            str5 = partnerLockerQRCodeInputHeader.directedID;
        }
        String str6 = str5;
        String str7 = str3;
        int i5 = i2;
        double d3 = d2;
        return partnerLockerQRCodeInputHeader.copy(str, str2, d3, i5, i3, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getDimUnit() {
        return this.dimUnit;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final double getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getParts() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidAccessPoints_release, reason: from getter */
    public final int getPartNum() {
        return this.partNum;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getKioskId() {
        return this.kioskId;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAccessCode() {
        return this.accessCode;
    }

    /* JADX INFO: renamed from: component8$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getDirectedID() {
        return this.directedID;
    }

    public final PartnerLockerQRCodeInputHeader copy(String locale, String dimUnit, double version, int parts, int partNum, String kioskId, String accessCode, String directedID) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(dimUnit, "dimUnit");
        Intrinsics.checkNotNullParameter(kioskId, "kioskId");
        Intrinsics.checkNotNullParameter(accessCode, "accessCode");
        Intrinsics.checkNotNullParameter(directedID, "directedID");
        return new PartnerLockerQRCodeInputHeader(locale, dimUnit, version, parts, partNum, kioskId, accessCode, directedID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerLockerQRCodeInputHeader)) {
            return false;
        }
        PartnerLockerQRCodeInputHeader partnerLockerQRCodeInputHeader = (PartnerLockerQRCodeInputHeader) other;
        return Intrinsics.areEqual(this.locale, partnerLockerQRCodeInputHeader.locale) && Intrinsics.areEqual(this.dimUnit, partnerLockerQRCodeInputHeader.dimUnit) && Double.compare(this.version, partnerLockerQRCodeInputHeader.version) == 0 && this.parts == partnerLockerQRCodeInputHeader.parts && this.partNum == partnerLockerQRCodeInputHeader.partNum && Intrinsics.areEqual(this.kioskId, partnerLockerQRCodeInputHeader.kioskId) && Intrinsics.areEqual(this.accessCode, partnerLockerQRCodeInputHeader.accessCode) && Intrinsics.areEqual(this.directedID, partnerLockerQRCodeInputHeader.directedID);
    }

    public final String getAccessCode$RabbitAndroidAccessPoints_release() {
        return this.accessCode;
    }

    public final String getDimUnit$RabbitAndroidAccessPoints_release() {
        return this.dimUnit;
    }

    public final String getDirectedID$RabbitAndroidAccessPoints_release() {
        return this.directedID;
    }

    public final String getKioskId$RabbitAndroidAccessPoints_release() {
        return this.kioskId;
    }

    public final String getLocale$RabbitAndroidAccessPoints_release() {
        return this.locale;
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
        return this.directedID.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.partNum, F$$ExternalSyntheticOutline0.m(this.parts, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.version, c$$ExternalSyntheticOutline0.m(this.locale.hashCode() * 31, 31, this.dimUnit), 31), 31), 31), 31, this.kioskId), 31, this.accessCode);
    }

    public String toString() {
        String str = this.locale;
        String str2 = this.dimUnit;
        double d2 = this.version;
        int i2 = this.parts;
        int i3 = this.partNum;
        String str3 = this.kioskId;
        String str4 = this.accessCode;
        String str5 = this.directedID;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PartnerLockerQRCodeInputHeader(locale=", str, ", dimUnit=", str2, ", version=");
        sbM.append(d2);
        sbM.append(", parts=");
        sbM.append(i2);
        sbM.append(", partNum=");
        sbM.append(i3);
        sbM.append(", kioskId=");
        sbM.append(str3);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", accessCode=", str4, ", directedID=", str5);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
