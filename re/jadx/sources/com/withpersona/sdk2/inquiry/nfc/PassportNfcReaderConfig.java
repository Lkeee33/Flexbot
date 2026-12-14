package com.withpersona.sdk2.inquiry.nfc;

import a.B$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.StyleRes;
import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyles$UiStepStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PassportNfcReaderConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/nfc/PassportNfcReaderConfig;", "Landroid/os/Parcelable;", "nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PassportNfcReaderConfig implements Parcelable {
    public static final Parcelable.Creator<PassportNfcReaderConfig> CREATOR = new Creator();
    public final boolean bacFallbackReconnectEnabled;
    public final String cardAccessNumber;
    public final GovernmentIdNfcScan.GovernmentIdNfcScanStyles componentStyles;
    public final List<NfcDataGroupType> enabledDataGroups;
    public final MrzKey mrzKey;
    public final PassportNfcStrings passportNfcStrings;
    public final StepStyles$UiStepStyle stepStyles;
    public final Integer theme;

    /* JADX INFO: compiled from: PassportNfcReaderConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PassportNfcReaderConfig> {
        @Override // android.os.Parcelable.Creator
        public final PassportNfcReaderConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            MrzKey mrzKeyCreateFromParcel = MrzKey.CREATOR.createFromParcel(parcel);
            PassportNfcStrings passportNfcStringsCreateFromParcel = PassportNfcStrings.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(NfcDataGroupType.valueOf(parcel.readString()));
            }
            return new PassportNfcReaderConfig(string, mrzKeyCreateFromParcel, passportNfcStringsCreateFromParcel, arrayList, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), (StepStyles$UiStepStyle) parcel.readParcelable(PassportNfcReaderConfig.class.getClassLoader()), (GovernmentIdNfcScan.GovernmentIdNfcScanStyles) parcel.readParcelable(PassportNfcReaderConfig.class.getClassLoader()), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final PassportNfcReaderConfig[] newArray(int i2) {
            return new PassportNfcReaderConfig[i2];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PassportNfcReaderConfig(String cardAccessNumber, MrzKey mrzKey, PassportNfcStrings passportNfcStrings, List<? extends NfcDataGroupType> enabledDataGroups, @StyleRes Integer num, StepStyles$UiStepStyle stepStyles$UiStepStyle, GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles, boolean z2) {
        Intrinsics.checkNotNullParameter(cardAccessNumber, "cardAccessNumber");
        Intrinsics.checkNotNullParameter(mrzKey, "mrzKey");
        Intrinsics.checkNotNullParameter(passportNfcStrings, "passportNfcStrings");
        Intrinsics.checkNotNullParameter(enabledDataGroups, "enabledDataGroups");
        this.cardAccessNumber = cardAccessNumber;
        this.mrzKey = mrzKey;
        this.passportNfcStrings = passportNfcStrings;
        this.enabledDataGroups = enabledDataGroups;
        this.theme = num;
        this.stepStyles = stepStyles$UiStepStyle;
        this.componentStyles = governmentIdNfcScanStyles;
        this.bacFallbackReconnectEnabled = z2;
    }

    public static PassportNfcReaderConfig copy$default(PassportNfcReaderConfig passportNfcReaderConfig, String cardAccessNumber, MrzKey mrzKey, PassportNfcStrings passportNfcStrings, List enabledDataGroups, Integer num, StepStyles$UiStepStyle stepStyles$UiStepStyle, GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cardAccessNumber = passportNfcReaderConfig.cardAccessNumber;
        }
        if ((i2 & 2) != 0) {
            mrzKey = passportNfcReaderConfig.mrzKey;
        }
        if ((i2 & 4) != 0) {
            passportNfcStrings = passportNfcReaderConfig.passportNfcStrings;
        }
        if ((i2 & 8) != 0) {
            enabledDataGroups = passportNfcReaderConfig.enabledDataGroups;
        }
        if ((i2 & 16) != 0) {
            num = passportNfcReaderConfig.theme;
        }
        if ((i2 & 32) != 0) {
            stepStyles$UiStepStyle = passportNfcReaderConfig.stepStyles;
        }
        if ((i2 & 64) != 0) {
            governmentIdNfcScanStyles = passportNfcReaderConfig.componentStyles;
        }
        if ((i2 & 128) != 0) {
            z2 = passportNfcReaderConfig.bacFallbackReconnectEnabled;
        }
        boolean z3 = z2;
        passportNfcReaderConfig.getClass();
        Intrinsics.checkNotNullParameter(cardAccessNumber, "cardAccessNumber");
        Intrinsics.checkNotNullParameter(mrzKey, "mrzKey");
        Intrinsics.checkNotNullParameter(passportNfcStrings, "passportNfcStrings");
        Intrinsics.checkNotNullParameter(enabledDataGroups, "enabledDataGroups");
        StepStyles$UiStepStyle stepStyles$UiStepStyle2 = stepStyles$UiStepStyle;
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles2 = governmentIdNfcScanStyles;
        Integer num2 = num;
        PassportNfcStrings passportNfcStrings2 = passportNfcStrings;
        return new PassportNfcReaderConfig(cardAccessNumber, mrzKey, passportNfcStrings2, enabledDataGroups, num2, stepStyles$UiStepStyle2, governmentIdNfcScanStyles2, z3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PassportNfcReaderConfig)) {
            return false;
        }
        PassportNfcReaderConfig passportNfcReaderConfig = (PassportNfcReaderConfig) obj;
        return Intrinsics.areEqual(this.cardAccessNumber, passportNfcReaderConfig.cardAccessNumber) && Intrinsics.areEqual(this.mrzKey, passportNfcReaderConfig.mrzKey) && Intrinsics.areEqual(this.passportNfcStrings, passportNfcReaderConfig.passportNfcStrings) && Intrinsics.areEqual(this.enabledDataGroups, passportNfcReaderConfig.enabledDataGroups) && Intrinsics.areEqual(this.theme, passportNfcReaderConfig.theme) && Intrinsics.areEqual(this.stepStyles, passportNfcReaderConfig.stepStyles) && Intrinsics.areEqual(this.componentStyles, passportNfcReaderConfig.componentStyles) && this.bacFallbackReconnectEnabled == passportNfcReaderConfig.bacFallbackReconnectEnabled;
    }

    public final int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m((this.passportNfcStrings.hashCode() + ((this.mrzKey.hashCode() + (this.cardAccessNumber.hashCode() * 31)) * 31)) * 31, 31, this.enabledDataGroups);
        Integer num = this.theme;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        StepStyles$UiStepStyle stepStyles$UiStepStyle = this.stepStyles;
        int iHashCode2 = (iHashCode + (stepStyles$UiStepStyle == null ? 0 : stepStyles$UiStepStyle.hashCode())) * 31;
        GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles = this.componentStyles;
        return Boolean.hashCode(this.bacFallbackReconnectEnabled) + ((iHashCode2 + (governmentIdNfcScanStyles != null ? governmentIdNfcScanStyles.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PassportNfcReaderConfig(cardAccessNumber=" + this.cardAccessNumber + ", mrzKey=" + this.mrzKey + ", passportNfcStrings=" + this.passportNfcStrings + ", enabledDataGroups=" + this.enabledDataGroups + ", theme=" + this.theme + ", stepStyles=" + this.stepStyles + ", componentStyles=" + this.componentStyles + ", bacFallbackReconnectEnabled=" + this.bacFallbackReconnectEnabled + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cardAccessNumber);
        this.mrzKey.writeToParcel(dest, i2);
        this.passportNfcStrings.writeToParcel(dest, i2);
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.enabledDataGroups, dest);
        while (itM.hasNext()) {
            dest.writeString(((NfcDataGroupType) itM.next()).name());
        }
        Integer num = this.theme;
        if (num == null) {
            dest.writeInt(0);
        } else {
            EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
        }
        dest.writeParcelable(this.stepStyles, i2);
        dest.writeParcelable(this.componentStyles, i2);
        dest.writeInt(this.bacFallbackReconnectEnabled ? 1 : 0);
    }
}
