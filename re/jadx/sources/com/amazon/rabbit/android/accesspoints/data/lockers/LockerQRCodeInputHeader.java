package com.amazon.rabbit.android.accesspoints.data.lockers;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockerQRCodeInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÂ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÂ\u0003J\t\u0010\u0010\u001a\u00020\bHÂ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\bHÂ\u0003J\t\u0010\u0012\u001a\u00020\bHÂ\u0003JG\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\bHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInputHeader;", "", "version", "", "parts", "", "partNum", "locale", "", "kioskId", "directedID", "<init>", "(DIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockerQRCodeInputHeader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String directedID;
    private final String kioskId;
    private final String locale;
    private final int partNum;
    private final int parts;
    private final double version;

    /* JADX INFO: compiled from: LockerQRCodeInput.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/data/lockers/LockerQRCodeInputHeader$Companion;", "", "<init>", "()V", "getLocale", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getLocale() {
            Locale locale = Locale.getDefault();
            if (locale == null) {
                RLog.i(Companion.class.getSimpleName(), "Empty locale received", (Throwable) null);
                return "";
            }
            if (locale.getCountry() != null) {
                String country = locale.getCountry();
                Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
                if (country.length() > 0) {
                    return Exif$$ExternalSyntheticOutline0.m(locale.getLanguage(), "_", locale.getCountry());
                }
            }
            String language = locale.getLanguage();
            Intrinsics.checkNotNull(language);
            return language;
        }
    }

    public LockerQRCodeInputHeader(double d2, int i2, int i3, String locale, String str, String directedID) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(directedID, "directedID");
        this.version = d2;
        this.parts = i2;
        this.partNum = i3;
        this.locale = locale;
        this.kioskId = str;
        this.directedID = directedID;
    }

    public /* synthetic */ LockerQRCodeInputHeader(double d2, int i2, int i3, String str, String str2, String str3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(d2, i2, i3, (i4 & 8) != 0 ? INSTANCE.getLocale() : str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final double getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final int getParts() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final int getPartNum() {
        return this.partNum;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getKioskId() {
        return this.kioskId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final String getDirectedID() {
        return this.directedID;
    }

    public static /* synthetic */ LockerQRCodeInputHeader copy$default(LockerQRCodeInputHeader lockerQRCodeInputHeader, double d2, int i2, int i3, String str, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            d2 = lockerQRCodeInputHeader.version;
        }
        double d3 = d2;
        if ((i4 & 2) != 0) {
            i2 = lockerQRCodeInputHeader.parts;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = lockerQRCodeInputHeader.partNum;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            str = lockerQRCodeInputHeader.locale;
        }
        String str4 = str;
        if ((i4 & 16) != 0) {
            str2 = lockerQRCodeInputHeader.kioskId;
        }
        String str5 = str2;
        if ((i4 & 32) != 0) {
            str3 = lockerQRCodeInputHeader.directedID;
        }
        return lockerQRCodeInputHeader.copy(d3, i5, i6, str4, str5, str3);
    }

    public final LockerQRCodeInputHeader copy(double version, int parts, int partNum, String locale, String kioskId, String directedID) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(directedID, "directedID");
        return new LockerQRCodeInputHeader(version, parts, partNum, locale, kioskId, directedID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockerQRCodeInputHeader)) {
            return false;
        }
        LockerQRCodeInputHeader lockerQRCodeInputHeader = (LockerQRCodeInputHeader) other;
        return Double.compare(this.version, lockerQRCodeInputHeader.version) == 0 && this.parts == lockerQRCodeInputHeader.parts && this.partNum == lockerQRCodeInputHeader.partNum && Intrinsics.areEqual(this.locale, lockerQRCodeInputHeader.locale) && Intrinsics.areEqual(this.kioskId, lockerQRCodeInputHeader.kioskId) && Intrinsics.areEqual(this.directedID, lockerQRCodeInputHeader.directedID);
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.partNum, F$$ExternalSyntheticOutline0.m(this.parts, Double.hashCode(this.version) * 31, 31), 31), 31, this.locale);
        String str = this.kioskId;
        return this.directedID.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        double d2 = this.version;
        int i2 = this.parts;
        int i3 = this.partNum;
        String str = this.locale;
        String str2 = this.kioskId;
        String str3 = this.directedID;
        StringBuilder sb = new StringBuilder("LockerQRCodeInputHeader(version=");
        sb.append(d2);
        sb.append(", parts=");
        sb.append(i2);
        sb.append(", partNum=");
        sb.append(i3);
        sb.append(", locale=");
        sb.append(str);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, ", kioskId=", str2, ", directedID=", str3);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
