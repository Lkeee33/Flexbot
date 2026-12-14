package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepTextBasedComponentStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$SelfieStepTextBasedComponentStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$SelfieStepTextBasedComponentStyle> CREATOR = new Creator();
    public final StepStyles$StepTextBasedComponentStyleContainer base;
    public final StepStyles$StepTextBasedComponentStyleContainer modal;
    public final StepStyles$StepTextBasedComponentStyleContainer selfieCaptureDisclaimerText;
    public final StepStyles$StepTextBasedComponentStyleContainer selfieCaptureHintText;
    public final StepStyles$StepTextBasedComponentStyleContainer selfieProcessingText;
    public final StepStyles$StepTextBasedComponentStyleContainer selfieSmallText;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$SelfieStepTextBasedComponentStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$SelfieStepTextBasedComponentStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$SelfieStepTextBasedComponentStyle(parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$SelfieStepTextBasedComponentStyle[] newArray(int i2) {
            return new StepStyles$SelfieStepTextBasedComponentStyle[i2];
        }
    }

    public StepStyles$SelfieStepTextBasedComponentStyle(StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer2, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer5, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer6) {
        this.base = stepStyles$StepTextBasedComponentStyleContainer;
        this.modal = stepStyles$StepTextBasedComponentStyleContainer2;
        this.selfieProcessingText = stepStyles$StepTextBasedComponentStyleContainer3;
        this.selfieCaptureHintText = stepStyles$StepTextBasedComponentStyleContainer4;
        this.selfieSmallText = stepStyles$StepTextBasedComponentStyleContainer5;
        this.selfieCaptureDisclaimerText = stepStyles$StepTextBasedComponentStyleContainer6;
    }

    public /* synthetic */ StepStyles$SelfieStepTextBasedComponentStyle(StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer2, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer5, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(stepStyles$StepTextBasedComponentStyleContainer, (i2 & 2) != 0 ? null : stepStyles$StepTextBasedComponentStyleContainer2, stepStyles$StepTextBasedComponentStyleContainer3, stepStyles$StepTextBasedComponentStyleContainer4, stepStyles$StepTextBasedComponentStyleContainer5, stepStyles$StepTextBasedComponentStyleContainer6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer = this.base;
        if (stepStyles$StepTextBasedComponentStyleContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer2 = this.modal;
        if (stepStyles$StepTextBasedComponentStyleContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer2.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3 = this.selfieProcessingText;
        if (stepStyles$StepTextBasedComponentStyleContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer3.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4 = this.selfieCaptureHintText;
        if (stepStyles$StepTextBasedComponentStyleContainer4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer4.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer5 = this.selfieSmallText;
        if (stepStyles$StepTextBasedComponentStyleContainer5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer5.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer6 = this.selfieCaptureDisclaimerText;
        if (stepStyles$StepTextBasedComponentStyleContainer6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer6.writeToParcel(dest, i2);
        }
    }
}
