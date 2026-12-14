package com.withpersona.sdk2.camera;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: BarcodeInfo.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/withpersona/sdk2/camera/BarcodeInfo;", "", "<init>", "()V", "Pdf417BarcodeInfo", "MrzBarcodeInfo", "Lcom/withpersona/sdk2/camera/BarcodeInfo$MrzBarcodeInfo;", "Lcom/withpersona/sdk2/camera/BarcodeInfo$Pdf417BarcodeInfo;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BarcodeInfo {

    /* JADX INFO: compiled from: BarcodeInfo.kt */
    public static final class MrzBarcodeInfo extends BarcodeInfo {
        public final Date birthdate;
        public final Date expirationDate;
        public final String extractionRawPayload;
        public final String identificationNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MrzBarcodeInfo(String extractionRawPayload, String str, Date date, Date date2) {
            super(0);
            Intrinsics.checkNotNullParameter(extractionRawPayload, "extractionRawPayload");
            this.extractionRawPayload = extractionRawPayload;
            this.identificationNumber = str;
            this.birthdate = date;
            this.expirationDate = date2;
        }

        public static MrzBarcodeInfo copy$default(MrzBarcodeInfo mrzBarcodeInfo, String extractionRawPayload, String str, Date date, Date date2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                extractionRawPayload = mrzBarcodeInfo.extractionRawPayload;
            }
            if ((i2 & 2) != 0) {
                str = mrzBarcodeInfo.identificationNumber;
            }
            if ((i2 & 4) != 0) {
                date = mrzBarcodeInfo.birthdate;
            }
            if ((i2 & 8) != 0) {
                date2 = mrzBarcodeInfo.expirationDate;
            }
            mrzBarcodeInfo.getClass();
            Intrinsics.checkNotNullParameter(extractionRawPayload, "extractionRawPayload");
            return new MrzBarcodeInfo(extractionRawPayload, str, date, date2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MrzBarcodeInfo)) {
                return false;
            }
            MrzBarcodeInfo mrzBarcodeInfo = (MrzBarcodeInfo) obj;
            return Intrinsics.areEqual(this.extractionRawPayload, mrzBarcodeInfo.extractionRawPayload) && Intrinsics.areEqual(this.identificationNumber, mrzBarcodeInfo.identificationNumber) && Intrinsics.areEqual(this.birthdate, mrzBarcodeInfo.birthdate) && Intrinsics.areEqual(this.expirationDate, mrzBarcodeInfo.expirationDate);
        }

        public final int hashCode() {
            int iHashCode = this.extractionRawPayload.hashCode() * 31;
            String str = this.identificationNumber;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Date date = this.birthdate;
            int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
            Date date2 = this.expirationDate;
            return iHashCode3 + (date2 != null ? date2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MrzBarcodeInfo(extractionRawPayload=", this.extractionRawPayload, ", identificationNumber=", this.identificationNumber, ", birthdate=");
            sbM.append(this.birthdate);
            sbM.append(", expirationDate=");
            sbM.append(this.expirationDate);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: BarcodeInfo.kt */
    public static final class Pdf417BarcodeInfo extends BarcodeInfo {
        public final String extractionRawPayload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pdf417BarcodeInfo(String extractionRawPayload) {
            super(0);
            Intrinsics.checkNotNullParameter(extractionRawPayload, "extractionRawPayload");
            this.extractionRawPayload = extractionRawPayload;
        }

        public static Pdf417BarcodeInfo copy$default(Pdf417BarcodeInfo pdf417BarcodeInfo, String extractionRawPayload, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                extractionRawPayload = pdf417BarcodeInfo.extractionRawPayload;
            }
            pdf417BarcodeInfo.getClass();
            Intrinsics.checkNotNullParameter(extractionRawPayload, "extractionRawPayload");
            return new Pdf417BarcodeInfo(extractionRawPayload);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Pdf417BarcodeInfo) && Intrinsics.areEqual(this.extractionRawPayload, ((Pdf417BarcodeInfo) obj).extractionRawPayload);
        }

        public final int hashCode() {
            return this.extractionRawPayload.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Pdf417BarcodeInfo(extractionRawPayload=", this.extractionRawPayload, CrashDetailKeys.CLOSED_PARENTHESIS);
        }

        public final AamvaExtraction values() {
            AamvaExtraction.INSTANCE.getClass();
            String str = this.extractionRawPayload;
            if (str == null) {
                return null;
            }
            if (!new Regex("^@\n\\u001e\r(ANSI |AAMVA)\\d{10}.+", RegexOption.DOT_MATCHES_ALL).matches(StringsKt__StringsKt.trim((CharSequence) str).toString()) || AamvaExtraction.Companion.parseField(str, AamvaExtraction.FIRST_NAME) == null || AamvaExtraction.Companion.parseField(str, AamvaExtraction.LAST_NAME) == null) {
                return null;
            }
            return new AamvaExtraction(AamvaExtraction.Companion.parseField(str, AamvaExtraction.FIRST_NAME), AamvaExtraction.Companion.parseField(str, AamvaExtraction.MIDDLE_NAME), AamvaExtraction.Companion.parseField(str, AamvaExtraction.LAST_NAME), AamvaExtraction.Companion.parseField(str, AamvaExtraction.GENDER), AamvaExtraction.Companion.parseField(str, AamvaExtraction.STREET), AamvaExtraction.Companion.parseField(str, AamvaExtraction.CITY), AamvaExtraction.Companion.parseField(str, AamvaExtraction.STATE), AamvaExtraction.Companion.parseField(str, AamvaExtraction.ZIP), AamvaExtraction.Companion.parseField(str, AamvaExtraction.LICENSE_NUMBER), AamvaExtraction.Companion.convertDate(AamvaExtraction.Companion.parseField(str, AamvaExtraction.ISSUE_DATE)), AamvaExtraction.Companion.convertDate(AamvaExtraction.Companion.parseField(str, AamvaExtraction.EXPIRY_DATE)), AamvaExtraction.Companion.convertDate(AamvaExtraction.Companion.parseField(str, AamvaExtraction.BIRTH_DATE)), AamvaExtraction.Companion.parseField(str, AamvaExtraction.ISSUING_COUNTRY), 1);
        }
    }

    private BarcodeInfo() {
    }

    public /* synthetic */ BarcodeInfo(int i2) {
        this();
    }
}
