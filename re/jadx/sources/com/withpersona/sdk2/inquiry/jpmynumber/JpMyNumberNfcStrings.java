package com.withpersona.sdk2.inquiry.jpmynumber;

import a.G$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.JpMyNumberNfcScan;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcReaderConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcStrings;", "Landroid/os/Parcelable;", "Companion", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JpMyNumberNfcStrings implements Parcelable {
    public final String closeButtonAccessibilityLabel;
    public final String errorModalChipNotDetectedText;
    public final String errorModalChipNotDetectedTitle;
    public final String errorModalGenericErrorText;
    public final String errorModalGenericErrorTitle;
    public final String errorModalIncorrectIdDetailsText;
    public final String errorModalIncorrectIdDetailsTitle;
    public final String errorModalLostConnectionText;
    public final String errorModalLostConnectionTitle;
    public final String errorModalTryAgainButtonText;
    public final String readingNfcMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public static final Parcelable.Creator<JpMyNumberNfcStrings> CREATOR = new Creator();

    /* JADX INFO: compiled from: JpMyNumberNfcReaderConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcStrings$Companion;", "", "<init>", "()V", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static JpMyNumberNfcStrings fromAttributes(JpMyNumberNfcScan.Attributes attributes) {
            return new JpMyNumberNfcStrings(attributes != null ? attributes.readingNfcMessage : null, attributes != null ? attributes.errorModalTryAgainButtonText : null, attributes != null ? attributes.errorModalChipNotDetectedTitle : null, attributes != null ? attributes.errorModalChipNotDetectedText : null, attributes != null ? attributes.errorModalLostConnectionTitle : null, attributes != null ? attributes.errorModalLostConnectionText : null, attributes != null ? attributes.errorModalIncorrectIdDetailsTitle : null, attributes != null ? attributes.errorModalIncorrectIdDetailsText : null, attributes != null ? attributes.errorModalGenericErrorTitle : null, attributes != null ? attributes.errorModalGenericErrorText : null, attributes != null ? attributes.closeButtonAccessibilityLabel : null);
        }
    }

    /* JADX INFO: compiled from: JpMyNumberNfcReaderConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JpMyNumberNfcStrings> {
        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcStrings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new JpMyNumberNfcStrings(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcStrings[] newArray(int i2) {
            return new JpMyNumberNfcStrings[i2];
        }
    }

    public JpMyNumberNfcStrings(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.readingNfcMessage = str;
        this.errorModalTryAgainButtonText = str2;
        this.errorModalChipNotDetectedTitle = str3;
        this.errorModalChipNotDetectedText = str4;
        this.errorModalLostConnectionTitle = str5;
        this.errorModalLostConnectionText = str6;
        this.errorModalIncorrectIdDetailsTitle = str7;
        this.errorModalIncorrectIdDetailsText = str8;
        this.errorModalGenericErrorTitle = str9;
        this.errorModalGenericErrorText = str10;
        this.closeButtonAccessibilityLabel = str11;
    }

    public static JpMyNumberNfcStrings copy$default(JpMyNumberNfcStrings jpMyNumberNfcStrings, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = jpMyNumberNfcStrings.readingNfcMessage;
        }
        if ((i2 & 2) != 0) {
            str2 = jpMyNumberNfcStrings.errorModalTryAgainButtonText;
        }
        if ((i2 & 4) != 0) {
            str3 = jpMyNumberNfcStrings.errorModalChipNotDetectedTitle;
        }
        if ((i2 & 8) != 0) {
            str4 = jpMyNumberNfcStrings.errorModalChipNotDetectedText;
        }
        if ((i2 & 16) != 0) {
            str5 = jpMyNumberNfcStrings.errorModalLostConnectionTitle;
        }
        if ((i2 & 32) != 0) {
            str6 = jpMyNumberNfcStrings.errorModalLostConnectionText;
        }
        if ((i2 & 64) != 0) {
            str7 = jpMyNumberNfcStrings.errorModalIncorrectIdDetailsTitle;
        }
        if ((i2 & 128) != 0) {
            str8 = jpMyNumberNfcStrings.errorModalIncorrectIdDetailsText;
        }
        if ((i2 & 256) != 0) {
            str9 = jpMyNumberNfcStrings.errorModalGenericErrorTitle;
        }
        if ((i2 & 512) != 0) {
            str10 = jpMyNumberNfcStrings.errorModalGenericErrorText;
        }
        if ((i2 & 1024) != 0) {
            str11 = jpMyNumberNfcStrings.closeButtonAccessibilityLabel;
        }
        String str12 = str11;
        jpMyNumberNfcStrings.getClass();
        String str13 = str10;
        String str14 = str8;
        String str15 = str6;
        String str16 = str9;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return new JpMyNumberNfcStrings(str, str2, str19, str4, str18, str15, str17, str14, str16, str13, str12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JpMyNumberNfcStrings)) {
            return false;
        }
        JpMyNumberNfcStrings jpMyNumberNfcStrings = (JpMyNumberNfcStrings) obj;
        return Intrinsics.areEqual(this.readingNfcMessage, jpMyNumberNfcStrings.readingNfcMessage) && Intrinsics.areEqual(this.errorModalTryAgainButtonText, jpMyNumberNfcStrings.errorModalTryAgainButtonText) && Intrinsics.areEqual(this.errorModalChipNotDetectedTitle, jpMyNumberNfcStrings.errorModalChipNotDetectedTitle) && Intrinsics.areEqual(this.errorModalChipNotDetectedText, jpMyNumberNfcStrings.errorModalChipNotDetectedText) && Intrinsics.areEqual(this.errorModalLostConnectionTitle, jpMyNumberNfcStrings.errorModalLostConnectionTitle) && Intrinsics.areEqual(this.errorModalLostConnectionText, jpMyNumberNfcStrings.errorModalLostConnectionText) && Intrinsics.areEqual(this.errorModalIncorrectIdDetailsTitle, jpMyNumberNfcStrings.errorModalIncorrectIdDetailsTitle) && Intrinsics.areEqual(this.errorModalIncorrectIdDetailsText, jpMyNumberNfcStrings.errorModalIncorrectIdDetailsText) && Intrinsics.areEqual(this.errorModalGenericErrorTitle, jpMyNumberNfcStrings.errorModalGenericErrorTitle) && Intrinsics.areEqual(this.errorModalGenericErrorText, jpMyNumberNfcStrings.errorModalGenericErrorText) && Intrinsics.areEqual(this.closeButtonAccessibilityLabel, jpMyNumberNfcStrings.closeButtonAccessibilityLabel);
    }

    public final int hashCode() {
        String str = this.readingNfcMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorModalTryAgainButtonText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorModalChipNotDetectedTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorModalChipNotDetectedText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorModalLostConnectionTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.errorModalLostConnectionText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorModalIncorrectIdDetailsTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.errorModalIncorrectIdDetailsText;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.errorModalGenericErrorTitle;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.errorModalGenericErrorText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.closeButtonAccessibilityLabel;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("JpMyNumberNfcStrings(readingNfcMessage=", this.readingNfcMessage, ", errorModalTryAgainButtonText=", this.errorModalTryAgainButtonText, ", errorModalChipNotDetectedTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalChipNotDetectedTitle, ", errorModalChipNotDetectedText=", this.errorModalChipNotDetectedText, ", errorModalLostConnectionTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalLostConnectionTitle, ", errorModalLostConnectionText=", this.errorModalLostConnectionText, ", errorModalIncorrectIdDetailsTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalIncorrectIdDetailsTitle, ", errorModalIncorrectIdDetailsText=", this.errorModalIncorrectIdDetailsText, ", errorModalGenericErrorTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalGenericErrorTitle, ", errorModalGenericErrorText=", this.errorModalGenericErrorText, ", closeButtonAccessibilityLabel=");
        return G$$ExternalSyntheticOutline0.m(sbM, this.closeButtonAccessibilityLabel, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.readingNfcMessage);
        dest.writeString(this.errorModalTryAgainButtonText);
        dest.writeString(this.errorModalChipNotDetectedTitle);
        dest.writeString(this.errorModalChipNotDetectedText);
        dest.writeString(this.errorModalLostConnectionTitle);
        dest.writeString(this.errorModalLostConnectionText);
        dest.writeString(this.errorModalIncorrectIdDetailsTitle);
        dest.writeString(this.errorModalIncorrectIdDetailsText);
        dest.writeString(this.errorModalGenericErrorTitle);
        dest.writeString(this.errorModalGenericErrorText);
        dest.writeString(this.closeButtonAccessibilityLabel);
    }
}
