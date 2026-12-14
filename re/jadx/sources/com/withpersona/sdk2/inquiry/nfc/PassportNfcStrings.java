package com.withpersona.sdk2.inquiry.nfc;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PassportNfcReaderConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/nfc/PassportNfcStrings;", "Landroid/os/Parcelable;", "nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PassportNfcStrings implements Parcelable {
    public static final Parcelable.Creator<PassportNfcStrings> CREATOR = new Creator();
    public final String authenticatingDescription;
    public final String authenticatingTitle;
    public final String authenticationErrorConfirmButtonText;
    public final String authenticationErrorText;
    public final String cancelNfcScan;
    public final String connectionLostConfirmButtonText;
    public final String connectionLostText;
    public final String enablePassportNfcCancelButtonText;
    public final String enablePassportNfcConfirmButtonText;
    public final String enablePassportNfcText;
    public final String errorModalChipNotDetectedText;
    public final String errorModalChipNotDetectedTitle;
    public final String errorModalGenericErrorText;
    public final String errorModalGenericErrorTitle;
    public final String errorModalIncorrectIdDetailsText;
    public final String errorModalIncorrectIdDetailsTitle;
    public final String errorModalLostConnectionText;
    public final String errorModalLostConnectionTitle;
    public final String errorModalReenterIdDetailsButtonText;
    public final String errorModalTroubleshootingTipsButtonText;
    public final String errorModalTryAgainButtonText;
    public final String genericErrorConfirmButtonText;
    public final String genericErrorText;
    public final String incorrectIdDetailsTransitionComponentName;
    public final String nfcScanPromptDescription;
    public final String nfcScanPromptTitle;
    public final String nfcScanSuccessDescription;
    public final String nfcScanSuccessTitle;
    public final String readingDescription;
    public final String readingTitle;
    public final String rescanDocumentPromptDescription;
    public final String rescanDocumentPromptTitle;
    public final String successfulScanTransitionComponentName;
    public final String unableToScanTransitionComponentName;

    /* JADX INFO: compiled from: PassportNfcReaderConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PassportNfcStrings> {
        @Override // android.os.Parcelable.Creator
        public final PassportNfcStrings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PassportNfcStrings(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final PassportNfcStrings[] newArray(int i2) {
            return new PassportNfcStrings[i2];
        }
    }

    public PassportNfcStrings(String nfcScanPromptTitle, String nfcScanPromptDescription, String authenticatingDescription, String authenticatingTitle, String readingDescription, String readingTitle, String cancelNfcScan, String nfcScanSuccessTitle, String nfcScanSuccessDescription, String enablePassportNfcText, String enablePassportNfcConfirmButtonText, String enablePassportNfcCancelButtonText, String connectionLostText, String connectionLostConfirmButtonText, String authenticationErrorText, String authenticationErrorConfirmButtonText, String genericErrorText, String genericErrorConfirmButtonText, String errorModalChipNotDetectedTitle, String errorModalChipNotDetectedText, String errorModalLostConnectionTitle, String errorModalLostConnectionText, String errorModalIncorrectIdDetailsTitle, String errorModalIncorrectIdDetailsText, String errorModalGenericErrorTitle, String errorModalGenericErrorText, String errorModalTryAgainButtonText, String errorModalTroubleshootingTipsButtonText, String errorModalReenterIdDetailsButtonText, String rescanDocumentPromptTitle, String rescanDocumentPromptDescription, String successfulScanTransitionComponentName, String unableToScanTransitionComponentName, String incorrectIdDetailsTransitionComponentName) {
        Intrinsics.checkNotNullParameter(nfcScanPromptTitle, "nfcScanPromptTitle");
        Intrinsics.checkNotNullParameter(nfcScanPromptDescription, "nfcScanPromptDescription");
        Intrinsics.checkNotNullParameter(authenticatingDescription, "authenticatingDescription");
        Intrinsics.checkNotNullParameter(authenticatingTitle, "authenticatingTitle");
        Intrinsics.checkNotNullParameter(readingDescription, "readingDescription");
        Intrinsics.checkNotNullParameter(readingTitle, "readingTitle");
        Intrinsics.checkNotNullParameter(cancelNfcScan, "cancelNfcScan");
        Intrinsics.checkNotNullParameter(nfcScanSuccessTitle, "nfcScanSuccessTitle");
        Intrinsics.checkNotNullParameter(nfcScanSuccessDescription, "nfcScanSuccessDescription");
        Intrinsics.checkNotNullParameter(enablePassportNfcText, "enablePassportNfcText");
        Intrinsics.checkNotNullParameter(enablePassportNfcConfirmButtonText, "enablePassportNfcConfirmButtonText");
        Intrinsics.checkNotNullParameter(enablePassportNfcCancelButtonText, "enablePassportNfcCancelButtonText");
        Intrinsics.checkNotNullParameter(connectionLostText, "connectionLostText");
        Intrinsics.checkNotNullParameter(connectionLostConfirmButtonText, "connectionLostConfirmButtonText");
        Intrinsics.checkNotNullParameter(authenticationErrorText, "authenticationErrorText");
        Intrinsics.checkNotNullParameter(authenticationErrorConfirmButtonText, "authenticationErrorConfirmButtonText");
        Intrinsics.checkNotNullParameter(genericErrorText, "genericErrorText");
        Intrinsics.checkNotNullParameter(genericErrorConfirmButtonText, "genericErrorConfirmButtonText");
        Intrinsics.checkNotNullParameter(errorModalChipNotDetectedTitle, "errorModalChipNotDetectedTitle");
        Intrinsics.checkNotNullParameter(errorModalChipNotDetectedText, "errorModalChipNotDetectedText");
        Intrinsics.checkNotNullParameter(errorModalLostConnectionTitle, "errorModalLostConnectionTitle");
        Intrinsics.checkNotNullParameter(errorModalLostConnectionText, "errorModalLostConnectionText");
        Intrinsics.checkNotNullParameter(errorModalIncorrectIdDetailsTitle, "errorModalIncorrectIdDetailsTitle");
        Intrinsics.checkNotNullParameter(errorModalIncorrectIdDetailsText, "errorModalIncorrectIdDetailsText");
        Intrinsics.checkNotNullParameter(errorModalGenericErrorTitle, "errorModalGenericErrorTitle");
        Intrinsics.checkNotNullParameter(errorModalGenericErrorText, "errorModalGenericErrorText");
        Intrinsics.checkNotNullParameter(errorModalTryAgainButtonText, "errorModalTryAgainButtonText");
        Intrinsics.checkNotNullParameter(errorModalTroubleshootingTipsButtonText, "errorModalTroubleshootingTipsButtonText");
        Intrinsics.checkNotNullParameter(errorModalReenterIdDetailsButtonText, "errorModalReenterIdDetailsButtonText");
        Intrinsics.checkNotNullParameter(rescanDocumentPromptTitle, "rescanDocumentPromptTitle");
        Intrinsics.checkNotNullParameter(rescanDocumentPromptDescription, "rescanDocumentPromptDescription");
        Intrinsics.checkNotNullParameter(successfulScanTransitionComponentName, "successfulScanTransitionComponentName");
        Intrinsics.checkNotNullParameter(unableToScanTransitionComponentName, "unableToScanTransitionComponentName");
        Intrinsics.checkNotNullParameter(incorrectIdDetailsTransitionComponentName, "incorrectIdDetailsTransitionComponentName");
        this.nfcScanPromptTitle = nfcScanPromptTitle;
        this.nfcScanPromptDescription = nfcScanPromptDescription;
        this.authenticatingDescription = authenticatingDescription;
        this.authenticatingTitle = authenticatingTitle;
        this.readingDescription = readingDescription;
        this.readingTitle = readingTitle;
        this.cancelNfcScan = cancelNfcScan;
        this.nfcScanSuccessTitle = nfcScanSuccessTitle;
        this.nfcScanSuccessDescription = nfcScanSuccessDescription;
        this.enablePassportNfcText = enablePassportNfcText;
        this.enablePassportNfcConfirmButtonText = enablePassportNfcConfirmButtonText;
        this.enablePassportNfcCancelButtonText = enablePassportNfcCancelButtonText;
        this.connectionLostText = connectionLostText;
        this.connectionLostConfirmButtonText = connectionLostConfirmButtonText;
        this.authenticationErrorText = authenticationErrorText;
        this.authenticationErrorConfirmButtonText = authenticationErrorConfirmButtonText;
        this.genericErrorText = genericErrorText;
        this.genericErrorConfirmButtonText = genericErrorConfirmButtonText;
        this.errorModalChipNotDetectedTitle = errorModalChipNotDetectedTitle;
        this.errorModalChipNotDetectedText = errorModalChipNotDetectedText;
        this.errorModalLostConnectionTitle = errorModalLostConnectionTitle;
        this.errorModalLostConnectionText = errorModalLostConnectionText;
        this.errorModalIncorrectIdDetailsTitle = errorModalIncorrectIdDetailsTitle;
        this.errorModalIncorrectIdDetailsText = errorModalIncorrectIdDetailsText;
        this.errorModalGenericErrorTitle = errorModalGenericErrorTitle;
        this.errorModalGenericErrorText = errorModalGenericErrorText;
        this.errorModalTryAgainButtonText = errorModalTryAgainButtonText;
        this.errorModalTroubleshootingTipsButtonText = errorModalTroubleshootingTipsButtonText;
        this.errorModalReenterIdDetailsButtonText = errorModalReenterIdDetailsButtonText;
        this.rescanDocumentPromptTitle = rescanDocumentPromptTitle;
        this.rescanDocumentPromptDescription = rescanDocumentPromptDescription;
        this.successfulScanTransitionComponentName = successfulScanTransitionComponentName;
        this.unableToScanTransitionComponentName = unableToScanTransitionComponentName;
        this.incorrectIdDetailsTransitionComponentName = incorrectIdDetailsTransitionComponentName;
    }

    public static PassportNfcStrings copy$default(PassportNfcStrings passportNfcStrings, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, int i2, int i3, Object obj) {
        String nfcScanPromptTitle = (i2 & 1) != 0 ? passportNfcStrings.nfcScanPromptTitle : str;
        String nfcScanPromptDescription = (i2 & 2) != 0 ? passportNfcStrings.nfcScanPromptDescription : str2;
        String authenticatingDescription = (i2 & 4) != 0 ? passportNfcStrings.authenticatingDescription : str3;
        String authenticatingTitle = (i2 & 8) != 0 ? passportNfcStrings.authenticatingTitle : str4;
        String readingDescription = (i2 & 16) != 0 ? passportNfcStrings.readingDescription : str5;
        String readingTitle = (i2 & 32) != 0 ? passportNfcStrings.readingTitle : str6;
        String cancelNfcScan = (i2 & 64) != 0 ? passportNfcStrings.cancelNfcScan : str7;
        String nfcScanSuccessTitle = (i2 & 128) != 0 ? passportNfcStrings.nfcScanSuccessTitle : str8;
        String nfcScanSuccessDescription = (i2 & 256) != 0 ? passportNfcStrings.nfcScanSuccessDescription : str9;
        String enablePassportNfcText = (i2 & 512) != 0 ? passportNfcStrings.enablePassportNfcText : str10;
        String enablePassportNfcConfirmButtonText = (i2 & 1024) != 0 ? passportNfcStrings.enablePassportNfcConfirmButtonText : str11;
        String enablePassportNfcCancelButtonText = (i2 & 2048) != 0 ? passportNfcStrings.enablePassportNfcCancelButtonText : str12;
        String connectionLostText = (i2 & 4096) != 0 ? passportNfcStrings.connectionLostText : str13;
        String connectionLostConfirmButtonText = (i2 & 8192) != 0 ? passportNfcStrings.connectionLostConfirmButtonText : str14;
        String authenticationErrorText = (i2 & 16384) != 0 ? passportNfcStrings.authenticationErrorText : str15;
        String authenticationErrorConfirmButtonText = (i2 & 32768) != 0 ? passportNfcStrings.authenticationErrorConfirmButtonText : str16;
        String genericErrorText = (i2 & 65536) != 0 ? passportNfcStrings.genericErrorText : str17;
        String genericErrorConfirmButtonText = (i2 & 131072) != 0 ? passportNfcStrings.genericErrorConfirmButtonText : str18;
        String errorModalChipNotDetectedTitle = (i2 & 262144) != 0 ? passportNfcStrings.errorModalChipNotDetectedTitle : str19;
        String errorModalChipNotDetectedText = (i2 & 524288) != 0 ? passportNfcStrings.errorModalChipNotDetectedText : str20;
        String errorModalLostConnectionTitle = (i2 & 1048576) != 0 ? passportNfcStrings.errorModalLostConnectionTitle : str21;
        String errorModalLostConnectionText = (i2 & 2097152) != 0 ? passportNfcStrings.errorModalLostConnectionText : str22;
        String errorModalIncorrectIdDetailsTitle = (i2 & 4194304) != 0 ? passportNfcStrings.errorModalIncorrectIdDetailsTitle : str23;
        String errorModalIncorrectIdDetailsText = (i2 & 8388608) != 0 ? passportNfcStrings.errorModalIncorrectIdDetailsText : str24;
        String errorModalGenericErrorTitle = (i2 & 16777216) != 0 ? passportNfcStrings.errorModalGenericErrorTitle : str25;
        String errorModalGenericErrorText = (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? passportNfcStrings.errorModalGenericErrorText : str26;
        String errorModalTryAgainButtonText = (i2 & 67108864) != 0 ? passportNfcStrings.errorModalTryAgainButtonText : str27;
        String errorModalTroubleshootingTipsButtonText = (i2 & 134217728) != 0 ? passportNfcStrings.errorModalTroubleshootingTipsButtonText : str28;
        String errorModalReenterIdDetailsButtonText = (i2 & 268435456) != 0 ? passportNfcStrings.errorModalReenterIdDetailsButtonText : str29;
        String rescanDocumentPromptTitle = (i2 & 536870912) != 0 ? passportNfcStrings.rescanDocumentPromptTitle : str30;
        String rescanDocumentPromptDescription = (i2 & 1073741824) != 0 ? passportNfcStrings.rescanDocumentPromptDescription : str31;
        String successfulScanTransitionComponentName = (i2 & Integer.MIN_VALUE) != 0 ? passportNfcStrings.successfulScanTransitionComponentName : str32;
        String unableToScanTransitionComponentName = (i3 & 1) != 0 ? passportNfcStrings.unableToScanTransitionComponentName : str33;
        String incorrectIdDetailsTransitionComponentName = (i3 & 2) != 0 ? passportNfcStrings.incorrectIdDetailsTransitionComponentName : str34;
        passportNfcStrings.getClass();
        Intrinsics.checkNotNullParameter(nfcScanPromptTitle, "nfcScanPromptTitle");
        Intrinsics.checkNotNullParameter(nfcScanPromptDescription, "nfcScanPromptDescription");
        Intrinsics.checkNotNullParameter(authenticatingDescription, "authenticatingDescription");
        Intrinsics.checkNotNullParameter(authenticatingTitle, "authenticatingTitle");
        Intrinsics.checkNotNullParameter(readingDescription, "readingDescription");
        Intrinsics.checkNotNullParameter(readingTitle, "readingTitle");
        Intrinsics.checkNotNullParameter(cancelNfcScan, "cancelNfcScan");
        Intrinsics.checkNotNullParameter(nfcScanSuccessTitle, "nfcScanSuccessTitle");
        Intrinsics.checkNotNullParameter(nfcScanSuccessDescription, "nfcScanSuccessDescription");
        Intrinsics.checkNotNullParameter(enablePassportNfcText, "enablePassportNfcText");
        Intrinsics.checkNotNullParameter(enablePassportNfcConfirmButtonText, "enablePassportNfcConfirmButtonText");
        Intrinsics.checkNotNullParameter(enablePassportNfcCancelButtonText, "enablePassportNfcCancelButtonText");
        Intrinsics.checkNotNullParameter(connectionLostText, "connectionLostText");
        Intrinsics.checkNotNullParameter(connectionLostConfirmButtonText, "connectionLostConfirmButtonText");
        Intrinsics.checkNotNullParameter(authenticationErrorText, "authenticationErrorText");
        Intrinsics.checkNotNullParameter(authenticationErrorConfirmButtonText, "authenticationErrorConfirmButtonText");
        Intrinsics.checkNotNullParameter(genericErrorText, "genericErrorText");
        Intrinsics.checkNotNullParameter(genericErrorConfirmButtonText, "genericErrorConfirmButtonText");
        Intrinsics.checkNotNullParameter(errorModalChipNotDetectedTitle, "errorModalChipNotDetectedTitle");
        Intrinsics.checkNotNullParameter(errorModalChipNotDetectedText, "errorModalChipNotDetectedText");
        Intrinsics.checkNotNullParameter(errorModalLostConnectionTitle, "errorModalLostConnectionTitle");
        Intrinsics.checkNotNullParameter(errorModalLostConnectionText, "errorModalLostConnectionText");
        Intrinsics.checkNotNullParameter(errorModalIncorrectIdDetailsTitle, "errorModalIncorrectIdDetailsTitle");
        Intrinsics.checkNotNullParameter(errorModalIncorrectIdDetailsText, "errorModalIncorrectIdDetailsText");
        Intrinsics.checkNotNullParameter(errorModalGenericErrorTitle, "errorModalGenericErrorTitle");
        Intrinsics.checkNotNullParameter(errorModalGenericErrorText, "errorModalGenericErrorText");
        Intrinsics.checkNotNullParameter(errorModalTryAgainButtonText, "errorModalTryAgainButtonText");
        Intrinsics.checkNotNullParameter(errorModalTroubleshootingTipsButtonText, "errorModalTroubleshootingTipsButtonText");
        Intrinsics.checkNotNullParameter(errorModalReenterIdDetailsButtonText, "errorModalReenterIdDetailsButtonText");
        Intrinsics.checkNotNullParameter(rescanDocumentPromptTitle, "rescanDocumentPromptTitle");
        Intrinsics.checkNotNullParameter(rescanDocumentPromptDescription, "rescanDocumentPromptDescription");
        Intrinsics.checkNotNullParameter(successfulScanTransitionComponentName, "successfulScanTransitionComponentName");
        Intrinsics.checkNotNullParameter(unableToScanTransitionComponentName, "unableToScanTransitionComponentName");
        Intrinsics.checkNotNullParameter(incorrectIdDetailsTransitionComponentName, "incorrectIdDetailsTransitionComponentName");
        return new PassportNfcStrings(nfcScanPromptTitle, nfcScanPromptDescription, authenticatingDescription, authenticatingTitle, readingDescription, readingTitle, cancelNfcScan, nfcScanSuccessTitle, nfcScanSuccessDescription, enablePassportNfcText, enablePassportNfcConfirmButtonText, enablePassportNfcCancelButtonText, connectionLostText, connectionLostConfirmButtonText, authenticationErrorText, authenticationErrorConfirmButtonText, genericErrorText, genericErrorConfirmButtonText, errorModalChipNotDetectedTitle, errorModalChipNotDetectedText, errorModalLostConnectionTitle, errorModalLostConnectionText, errorModalIncorrectIdDetailsTitle, errorModalIncorrectIdDetailsText, errorModalGenericErrorTitle, errorModalGenericErrorText, errorModalTryAgainButtonText, errorModalTroubleshootingTipsButtonText, errorModalReenterIdDetailsButtonText, rescanDocumentPromptTitle, rescanDocumentPromptDescription, successfulScanTransitionComponentName, unableToScanTransitionComponentName, incorrectIdDetailsTransitionComponentName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PassportNfcStrings)) {
            return false;
        }
        PassportNfcStrings passportNfcStrings = (PassportNfcStrings) obj;
        return Intrinsics.areEqual(this.nfcScanPromptTitle, passportNfcStrings.nfcScanPromptTitle) && Intrinsics.areEqual(this.nfcScanPromptDescription, passportNfcStrings.nfcScanPromptDescription) && Intrinsics.areEqual(this.authenticatingDescription, passportNfcStrings.authenticatingDescription) && Intrinsics.areEqual(this.authenticatingTitle, passportNfcStrings.authenticatingTitle) && Intrinsics.areEqual(this.readingDescription, passportNfcStrings.readingDescription) && Intrinsics.areEqual(this.readingTitle, passportNfcStrings.readingTitle) && Intrinsics.areEqual(this.cancelNfcScan, passportNfcStrings.cancelNfcScan) && Intrinsics.areEqual(this.nfcScanSuccessTitle, passportNfcStrings.nfcScanSuccessTitle) && Intrinsics.areEqual(this.nfcScanSuccessDescription, passportNfcStrings.nfcScanSuccessDescription) && Intrinsics.areEqual(this.enablePassportNfcText, passportNfcStrings.enablePassportNfcText) && Intrinsics.areEqual(this.enablePassportNfcConfirmButtonText, passportNfcStrings.enablePassportNfcConfirmButtonText) && Intrinsics.areEqual(this.enablePassportNfcCancelButtonText, passportNfcStrings.enablePassportNfcCancelButtonText) && Intrinsics.areEqual(this.connectionLostText, passportNfcStrings.connectionLostText) && Intrinsics.areEqual(this.connectionLostConfirmButtonText, passportNfcStrings.connectionLostConfirmButtonText) && Intrinsics.areEqual(this.authenticationErrorText, passportNfcStrings.authenticationErrorText) && Intrinsics.areEqual(this.authenticationErrorConfirmButtonText, passportNfcStrings.authenticationErrorConfirmButtonText) && Intrinsics.areEqual(this.genericErrorText, passportNfcStrings.genericErrorText) && Intrinsics.areEqual(this.genericErrorConfirmButtonText, passportNfcStrings.genericErrorConfirmButtonText) && Intrinsics.areEqual(this.errorModalChipNotDetectedTitle, passportNfcStrings.errorModalChipNotDetectedTitle) && Intrinsics.areEqual(this.errorModalChipNotDetectedText, passportNfcStrings.errorModalChipNotDetectedText) && Intrinsics.areEqual(this.errorModalLostConnectionTitle, passportNfcStrings.errorModalLostConnectionTitle) && Intrinsics.areEqual(this.errorModalLostConnectionText, passportNfcStrings.errorModalLostConnectionText) && Intrinsics.areEqual(this.errorModalIncorrectIdDetailsTitle, passportNfcStrings.errorModalIncorrectIdDetailsTitle) && Intrinsics.areEqual(this.errorModalIncorrectIdDetailsText, passportNfcStrings.errorModalIncorrectIdDetailsText) && Intrinsics.areEqual(this.errorModalGenericErrorTitle, passportNfcStrings.errorModalGenericErrorTitle) && Intrinsics.areEqual(this.errorModalGenericErrorText, passportNfcStrings.errorModalGenericErrorText) && Intrinsics.areEqual(this.errorModalTryAgainButtonText, passportNfcStrings.errorModalTryAgainButtonText) && Intrinsics.areEqual(this.errorModalTroubleshootingTipsButtonText, passportNfcStrings.errorModalTroubleshootingTipsButtonText) && Intrinsics.areEqual(this.errorModalReenterIdDetailsButtonText, passportNfcStrings.errorModalReenterIdDetailsButtonText) && Intrinsics.areEqual(this.rescanDocumentPromptTitle, passportNfcStrings.rescanDocumentPromptTitle) && Intrinsics.areEqual(this.rescanDocumentPromptDescription, passportNfcStrings.rescanDocumentPromptDescription) && Intrinsics.areEqual(this.successfulScanTransitionComponentName, passportNfcStrings.successfulScanTransitionComponentName) && Intrinsics.areEqual(this.unableToScanTransitionComponentName, passportNfcStrings.unableToScanTransitionComponentName) && Intrinsics.areEqual(this.incorrectIdDetailsTransitionComponentName, passportNfcStrings.incorrectIdDetailsTransitionComponentName);
    }

    public final int hashCode() {
        return this.incorrectIdDetailsTransitionComponentName.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.nfcScanPromptTitle.hashCode() * 31, 31, this.nfcScanPromptDescription), 31, this.authenticatingDescription), 31, this.authenticatingTitle), 31, this.readingDescription), 31, this.readingTitle), 31, this.cancelNfcScan), 31, this.nfcScanSuccessTitle), 31, this.nfcScanSuccessDescription), 31, this.enablePassportNfcText), 31, this.enablePassportNfcConfirmButtonText), 31, this.enablePassportNfcCancelButtonText), 31, this.connectionLostText), 31, this.connectionLostConfirmButtonText), 31, this.authenticationErrorText), 31, this.authenticationErrorConfirmButtonText), 31, this.genericErrorText), 31, this.genericErrorConfirmButtonText), 31, this.errorModalChipNotDetectedTitle), 31, this.errorModalChipNotDetectedText), 31, this.errorModalLostConnectionTitle), 31, this.errorModalLostConnectionText), 31, this.errorModalIncorrectIdDetailsTitle), 31, this.errorModalIncorrectIdDetailsText), 31, this.errorModalGenericErrorTitle), 31, this.errorModalGenericErrorText), 31, this.errorModalTryAgainButtonText), 31, this.errorModalTroubleshootingTipsButtonText), 31, this.errorModalReenterIdDetailsButtonText), 31, this.rescanDocumentPromptTitle), 31, this.rescanDocumentPromptDescription), 31, this.successfulScanTransitionComponentName), 31, this.unableToScanTransitionComponentName);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PassportNfcStrings(nfcScanPromptTitle=", this.nfcScanPromptTitle, ", nfcScanPromptDescription=", this.nfcScanPromptDescription, ", authenticatingDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.authenticatingDescription, ", authenticatingTitle=", this.authenticatingTitle, ", readingDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.readingDescription, ", readingTitle=", this.readingTitle, ", cancelNfcScan=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.cancelNfcScan, ", nfcScanSuccessTitle=", this.nfcScanSuccessTitle, ", nfcScanSuccessDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.nfcScanSuccessDescription, ", enablePassportNfcText=", this.enablePassportNfcText, ", enablePassportNfcConfirmButtonText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.enablePassportNfcConfirmButtonText, ", enablePassportNfcCancelButtonText=", this.enablePassportNfcCancelButtonText, ", connectionLostText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.connectionLostText, ", connectionLostConfirmButtonText=", this.connectionLostConfirmButtonText, ", authenticationErrorText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.authenticationErrorText, ", authenticationErrorConfirmButtonText=", this.authenticationErrorConfirmButtonText, ", genericErrorText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.genericErrorText, ", genericErrorConfirmButtonText=", this.genericErrorConfirmButtonText, ", errorModalChipNotDetectedTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalChipNotDetectedTitle, ", errorModalChipNotDetectedText=", this.errorModalChipNotDetectedText, ", errorModalLostConnectionTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalLostConnectionTitle, ", errorModalLostConnectionText=", this.errorModalLostConnectionText, ", errorModalIncorrectIdDetailsTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalIncorrectIdDetailsTitle, ", errorModalIncorrectIdDetailsText=", this.errorModalIncorrectIdDetailsText, ", errorModalGenericErrorTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalGenericErrorTitle, ", errorModalGenericErrorText=", this.errorModalGenericErrorText, ", errorModalTryAgainButtonText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalTryAgainButtonText, ", errorModalTroubleshootingTipsButtonText=", this.errorModalTroubleshootingTipsButtonText, ", errorModalReenterIdDetailsButtonText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.errorModalReenterIdDetailsButtonText, ", rescanDocumentPromptTitle=", this.rescanDocumentPromptTitle, ", rescanDocumentPromptDescription=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.rescanDocumentPromptDescription, ", successfulScanTransitionComponentName=", this.successfulScanTransitionComponentName, ", unableToScanTransitionComponentName=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, this.unableToScanTransitionComponentName, ", incorrectIdDetailsTransitionComponentName=", this.incorrectIdDetailsTransitionComponentName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.nfcScanPromptTitle);
        dest.writeString(this.nfcScanPromptDescription);
        dest.writeString(this.authenticatingDescription);
        dest.writeString(this.authenticatingTitle);
        dest.writeString(this.readingDescription);
        dest.writeString(this.readingTitle);
        dest.writeString(this.cancelNfcScan);
        dest.writeString(this.nfcScanSuccessTitle);
        dest.writeString(this.nfcScanSuccessDescription);
        dest.writeString(this.enablePassportNfcText);
        dest.writeString(this.enablePassportNfcConfirmButtonText);
        dest.writeString(this.enablePassportNfcCancelButtonText);
        dest.writeString(this.connectionLostText);
        dest.writeString(this.connectionLostConfirmButtonText);
        dest.writeString(this.authenticationErrorText);
        dest.writeString(this.authenticationErrorConfirmButtonText);
        dest.writeString(this.genericErrorText);
        dest.writeString(this.genericErrorConfirmButtonText);
        dest.writeString(this.errorModalChipNotDetectedTitle);
        dest.writeString(this.errorModalChipNotDetectedText);
        dest.writeString(this.errorModalLostConnectionTitle);
        dest.writeString(this.errorModalLostConnectionText);
        dest.writeString(this.errorModalIncorrectIdDetailsTitle);
        dest.writeString(this.errorModalIncorrectIdDetailsText);
        dest.writeString(this.errorModalGenericErrorTitle);
        dest.writeString(this.errorModalGenericErrorText);
        dest.writeString(this.errorModalTryAgainButtonText);
        dest.writeString(this.errorModalTroubleshootingTipsButtonText);
        dest.writeString(this.errorModalReenterIdDetailsButtonText);
        dest.writeString(this.rescanDocumentPromptTitle);
        dest.writeString(this.rescanDocumentPromptDescription);
        dest.writeString(this.successfulScanTransitionComponentName);
        dest.writeString(this.unableToScanTransitionComponentName);
        dest.writeString(this.incorrectIdDetailsTransitionComponentName);
    }
}
