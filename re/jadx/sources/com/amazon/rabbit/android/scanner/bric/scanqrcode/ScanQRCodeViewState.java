package com.amazon.rabbit.android.scanner.bric.scanqrcode;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/scanqrcode/ScanQRCodeViewState;", "", "<init>", "()V", "Initial", "Lcom/amazon/rabbit/android/scanner/bric/scanqrcode/ScanQRCodeViewState$Initial;", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanQRCodeViewState {

    /* JADX INFO: compiled from: ScanQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/scanner/bric/scanqrcode/ScanQRCodeViewState$Initial;", "Lcom/amazon/rabbit/android/scanner/bric/scanqrcode/ScanQRCodeViewState;", "errorAlertTitle", "", "errorAlertMessage", "manualEntryInstructions", "immediateErrorAlertTitle", "immediateErrorAlertMessage", "footerLabel", "footerButtonText", "deviceOfflineAlertTitle", "deviceOfflineAlertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorAlertTitle", "()Ljava/lang/String;", "getErrorAlertMessage", "getManualEntryInstructions", "getImmediateErrorAlertTitle", "getImmediateErrorAlertMessage", "getFooterLabel", "getFooterButtonText", "getDeviceOfflineAlertTitle", "getDeviceOfflineAlertMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidScanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initial extends ScanQRCodeViewState {
        private final String deviceOfflineAlertMessage;
        private final String deviceOfflineAlertTitle;
        private final String errorAlertMessage;
        private final String errorAlertTitle;
        private final String footerButtonText;
        private final String footerLabel;
        private final String immediateErrorAlertMessage;
        private final String immediateErrorAlertTitle;
        private final String manualEntryInstructions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initial(String errorAlertTitle, String errorAlertMessage, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            super(null);
            Intrinsics.checkNotNullParameter(errorAlertTitle, "errorAlertTitle");
            Intrinsics.checkNotNullParameter(errorAlertMessage, "errorAlertMessage");
            this.errorAlertTitle = errorAlertTitle;
            this.errorAlertMessage = errorAlertMessage;
            this.manualEntryInstructions = str;
            this.immediateErrorAlertTitle = str2;
            this.immediateErrorAlertMessage = str3;
            this.footerLabel = str4;
            this.footerButtonText = str5;
            this.deviceOfflineAlertTitle = str6;
            this.deviceOfflineAlertMessage = str7;
        }

        public static /* synthetic */ Initial copy$default(Initial initial, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = initial.errorAlertTitle;
            }
            if ((i2 & 2) != 0) {
                str2 = initial.errorAlertMessage;
            }
            if ((i2 & 4) != 0) {
                str3 = initial.manualEntryInstructions;
            }
            if ((i2 & 8) != 0) {
                str4 = initial.immediateErrorAlertTitle;
            }
            if ((i2 & 16) != 0) {
                str5 = initial.immediateErrorAlertMessage;
            }
            if ((i2 & 32) != 0) {
                str6 = initial.footerLabel;
            }
            if ((i2 & 64) != 0) {
                str7 = initial.footerButtonText;
            }
            if ((i2 & 128) != 0) {
                str8 = initial.deviceOfflineAlertTitle;
            }
            if ((i2 & 256) != 0) {
                str9 = initial.deviceOfflineAlertMessage;
            }
            String str10 = str8;
            String str11 = str9;
            String str12 = str6;
            String str13 = str7;
            String str14 = str5;
            String str15 = str3;
            return initial.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorAlertTitle() {
            return this.errorAlertTitle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorAlertMessage() {
            return this.errorAlertMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getManualEntryInstructions() {
            return this.manualEntryInstructions;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getImmediateErrorAlertTitle() {
            return this.immediateErrorAlertTitle;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getImmediateErrorAlertMessage() {
            return this.immediateErrorAlertMessage;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFooterLabel() {
            return this.footerLabel;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getFooterButtonText() {
            return this.footerButtonText;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDeviceOfflineAlertTitle() {
            return this.deviceOfflineAlertTitle;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getDeviceOfflineAlertMessage() {
            return this.deviceOfflineAlertMessage;
        }

        public final Initial copy(String errorAlertTitle, String errorAlertMessage, String manualEntryInstructions, String immediateErrorAlertTitle, String immediateErrorAlertMessage, String footerLabel, String footerButtonText, String deviceOfflineAlertTitle, String deviceOfflineAlertMessage) {
            Intrinsics.checkNotNullParameter(errorAlertTitle, "errorAlertTitle");
            Intrinsics.checkNotNullParameter(errorAlertMessage, "errorAlertMessage");
            return new Initial(errorAlertTitle, errorAlertMessage, manualEntryInstructions, immediateErrorAlertTitle, immediateErrorAlertMessage, footerLabel, footerButtonText, deviceOfflineAlertTitle, deviceOfflineAlertMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initial)) {
                return false;
            }
            Initial initial = (Initial) other;
            return Intrinsics.areEqual(this.errorAlertTitle, initial.errorAlertTitle) && Intrinsics.areEqual(this.errorAlertMessage, initial.errorAlertMessage) && Intrinsics.areEqual(this.manualEntryInstructions, initial.manualEntryInstructions) && Intrinsics.areEqual(this.immediateErrorAlertTitle, initial.immediateErrorAlertTitle) && Intrinsics.areEqual(this.immediateErrorAlertMessage, initial.immediateErrorAlertMessage) && Intrinsics.areEqual(this.footerLabel, initial.footerLabel) && Intrinsics.areEqual(this.footerButtonText, initial.footerButtonText) && Intrinsics.areEqual(this.deviceOfflineAlertTitle, initial.deviceOfflineAlertTitle) && Intrinsics.areEqual(this.deviceOfflineAlertMessage, initial.deviceOfflineAlertMessage);
        }

        public final String getDeviceOfflineAlertMessage() {
            return this.deviceOfflineAlertMessage;
        }

        public final String getDeviceOfflineAlertTitle() {
            return this.deviceOfflineAlertTitle;
        }

        public final String getErrorAlertMessage() {
            return this.errorAlertMessage;
        }

        public final String getErrorAlertTitle() {
            return this.errorAlertTitle;
        }

        public final String getFooterButtonText() {
            return this.footerButtonText;
        }

        public final String getFooterLabel() {
            return this.footerLabel;
        }

        public final String getImmediateErrorAlertMessage() {
            return this.immediateErrorAlertMessage;
        }

        public final String getImmediateErrorAlertTitle() {
            return this.immediateErrorAlertTitle;
        }

        public final String getManualEntryInstructions() {
            return this.manualEntryInstructions;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.errorAlertTitle.hashCode() * 31, 31, this.errorAlertMessage);
            String str = this.manualEntryInstructions;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.immediateErrorAlertTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.immediateErrorAlertMessage;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.footerLabel;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.footerButtonText;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.deviceOfflineAlertTitle;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.deviceOfflineAlertMessage;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        public String toString() {
            String str = this.errorAlertTitle;
            String str2 = this.errorAlertMessage;
            String str3 = this.manualEntryInstructions;
            String str4 = this.immediateErrorAlertTitle;
            String str5 = this.immediateErrorAlertMessage;
            String str6 = this.footerLabel;
            String str7 = this.footerButtonText;
            String str8 = this.deviceOfflineAlertTitle;
            String str9 = this.deviceOfflineAlertMessage;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Initial(errorAlertTitle=", str, ", errorAlertMessage=", str2, ", manualEntryInstructions=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", immediateErrorAlertTitle=", str4, ", immediateErrorAlertMessage=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", footerLabel=", str6, ", footerButtonText=");
            MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", deviceOfflineAlertTitle=", str8, ", deviceOfflineAlertMessage=");
            return G$$ExternalSyntheticOutline0.m(sbM, str9, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ScanQRCodeViewState() {
    }

    public /* synthetic */ ScanQRCodeViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
