package com.withpersona.sdk2.inquiry.jpmynumber;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.StyleRes;
import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyles$UiStepStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcReaderConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcReaderConfig;", "Landroid/os/Parcelable;", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JpMyNumberNfcReaderConfig implements Parcelable {
    public static final Parcelable.Creator<JpMyNumberNfcReaderConfig> CREATOR = new Creator();
    public final JpMyNumberNfcOperation operation;
    public final JpMyNumberNfcScanMethod scanMethod;
    public final StepStyles$UiStepStyle stepStyles;
    public final JpMyNumberNfcStrings strings;
    public final JpMyNumberNfcScan.JpMyNumberNfcScanStyles styles;
    public final Integer theme;
    public final JpMyNumberNfcScan.TransitionComponents transitionComponents;

    /* JADX INFO: compiled from: JpMyNumberNfcReaderConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JpMyNumberNfcReaderConfig> {
        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcReaderConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new JpMyNumberNfcReaderConfig(JpMyNumberNfcOperation.valueOf(parcel.readString()), JpMyNumberNfcStrings.CREATOR.createFromParcel(parcel), (JpMyNumberNfcScan.TransitionComponents) parcel.readParcelable(JpMyNumberNfcReaderConfig.class.getClassLoader()), (JpMyNumberNfcScan.JpMyNumberNfcScanStyles) parcel.readParcelable(JpMyNumberNfcReaderConfig.class.getClassLoader()), (StepStyles$UiStepStyle) parcel.readParcelable(JpMyNumberNfcReaderConfig.class.getClassLoader()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), JpMyNumberNfcScanMethod.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final JpMyNumberNfcReaderConfig[] newArray(int i2) {
            return new JpMyNumberNfcReaderConfig[i2];
        }
    }

    public JpMyNumberNfcReaderConfig(JpMyNumberNfcOperation operation, JpMyNumberNfcStrings strings, JpMyNumberNfcScan.TransitionComponents transitionComponents, JpMyNumberNfcScan.JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles, StepStyles$UiStepStyle stepStyles$UiStepStyle, @StyleRes Integer num, JpMyNumberNfcScanMethod scanMethod) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(scanMethod, "scanMethod");
        this.operation = operation;
        this.strings = strings;
        this.transitionComponents = transitionComponents;
        this.styles = jpMyNumberNfcScanStyles;
        this.stepStyles = stepStyles$UiStepStyle;
        this.theme = num;
        this.scanMethod = scanMethod;
    }

    public static JpMyNumberNfcReaderConfig copy$default(JpMyNumberNfcReaderConfig jpMyNumberNfcReaderConfig, JpMyNumberNfcOperation operation, JpMyNumberNfcStrings strings, JpMyNumberNfcScan.TransitionComponents transitionComponents, JpMyNumberNfcScan.JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles, StepStyles$UiStepStyle stepStyles$UiStepStyle, Integer num, JpMyNumberNfcScanMethod jpMyNumberNfcScanMethod, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            operation = jpMyNumberNfcReaderConfig.operation;
        }
        if ((i2 & 2) != 0) {
            strings = jpMyNumberNfcReaderConfig.strings;
        }
        if ((i2 & 4) != 0) {
            transitionComponents = jpMyNumberNfcReaderConfig.transitionComponents;
        }
        if ((i2 & 8) != 0) {
            jpMyNumberNfcScanStyles = jpMyNumberNfcReaderConfig.styles;
        }
        if ((i2 & 16) != 0) {
            stepStyles$UiStepStyle = jpMyNumberNfcReaderConfig.stepStyles;
        }
        if ((i2 & 32) != 0) {
            num = jpMyNumberNfcReaderConfig.theme;
        }
        if ((i2 & 64) != 0) {
            jpMyNumberNfcScanMethod = jpMyNumberNfcReaderConfig.scanMethod;
        }
        JpMyNumberNfcScanMethod scanMethod = jpMyNumberNfcScanMethod;
        jpMyNumberNfcReaderConfig.getClass();
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(scanMethod, "scanMethod");
        Integer num2 = num;
        StepStyles$UiStepStyle stepStyles$UiStepStyle2 = stepStyles$UiStepStyle;
        JpMyNumberNfcScan.TransitionComponents transitionComponents2 = transitionComponents;
        return new JpMyNumberNfcReaderConfig(operation, strings, transitionComponents2, jpMyNumberNfcScanStyles, stepStyles$UiStepStyle2, num2, scanMethod);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JpMyNumberNfcReaderConfig)) {
            return false;
        }
        JpMyNumberNfcReaderConfig jpMyNumberNfcReaderConfig = (JpMyNumberNfcReaderConfig) obj;
        return this.operation == jpMyNumberNfcReaderConfig.operation && Intrinsics.areEqual(this.strings, jpMyNumberNfcReaderConfig.strings) && Intrinsics.areEqual(this.transitionComponents, jpMyNumberNfcReaderConfig.transitionComponents) && Intrinsics.areEqual(this.styles, jpMyNumberNfcReaderConfig.styles) && Intrinsics.areEqual(this.stepStyles, jpMyNumberNfcReaderConfig.stepStyles) && Intrinsics.areEqual(this.theme, jpMyNumberNfcReaderConfig.theme) && this.scanMethod == jpMyNumberNfcReaderConfig.scanMethod;
    }

    public final int hashCode() {
        int iHashCode = (this.strings.hashCode() + (this.operation.hashCode() * 31)) * 31;
        JpMyNumberNfcScan.TransitionComponents transitionComponents = this.transitionComponents;
        int iHashCode2 = (iHashCode + (transitionComponents == null ? 0 : transitionComponents.hashCode())) * 31;
        JpMyNumberNfcScan.JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles = this.styles;
        int iHashCode3 = (iHashCode2 + (jpMyNumberNfcScanStyles == null ? 0 : jpMyNumberNfcScanStyles.hashCode())) * 31;
        StepStyles$UiStepStyle stepStyles$UiStepStyle = this.stepStyles;
        int iHashCode4 = (iHashCode3 + (stepStyles$UiStepStyle == null ? 0 : stepStyles$UiStepStyle.hashCode())) * 31;
        Integer num = this.theme;
        return this.scanMethod.hashCode() + ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "JpMyNumberNfcReaderConfig(operation=" + this.operation + ", strings=" + this.strings + ", transitionComponents=" + this.transitionComponents + ", styles=" + this.styles + ", stepStyles=" + this.stepStyles + ", theme=" + this.theme + ", scanMethod=" + this.scanMethod + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.operation.name());
        this.strings.writeToParcel(dest, i2);
        dest.writeParcelable(this.transitionComponents, i2);
        dest.writeParcelable(this.styles, i2);
        dest.writeParcelable(this.stepStyles, i2);
        Integer num = this.theme;
        if (num == null) {
            dest.writeInt(0);
        } else {
            EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
        }
        dest.writeString(this.scanMethod.name());
    }
}
