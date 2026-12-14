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
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepTextBasedComponentStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$GovernmentIdStepTextBasedComponentStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$GovernmentIdStepTextBasedComponentStyle> CREATOR = new Creator();
    public final StepStyles$StepTextBasedComponentStyleContainer base;
    public final StepStyles$StepTextBasedComponentStyleContainer governmentIdCaptureDescription;
    public final StepStyles$StepTextBasedComponentStyleContainer governmentIdCaptureHintText;
    public final StepStyles$StepTextBasedComponentStyleContainer governmentIdProcessingText;
    public final StepStyles$StepTextBasedComponentStyleContainer governmentIdVerticalOption;
    public final StepStyles$StepTextBasedComponentStyleContainer modal;
    public final StepStyles$StepTextBasedComponentStyleContainer staticCaptureTipsSubtext;
    public final StepStyles$StepTextBasedComponentStyleContainer staticCaptureTipsTitle;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$GovernmentIdStepTextBasedComponentStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepTextBasedComponentStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$GovernmentIdStepTextBasedComponentStyle(parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepTextBasedComponentStyle[] newArray(int i2) {
            return new StepStyles$GovernmentIdStepTextBasedComponentStyle[i2];
        }
    }

    public StepStyles$GovernmentIdStepTextBasedComponentStyle(StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer2, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer5, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer6, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer7, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer8) {
        this.base = stepStyles$StepTextBasedComponentStyleContainer;
        this.modal = stepStyles$StepTextBasedComponentStyleContainer2;
        this.governmentIdVerticalOption = stepStyles$StepTextBasedComponentStyleContainer3;
        this.governmentIdCaptureHintText = stepStyles$StepTextBasedComponentStyleContainer4;
        this.governmentIdCaptureDescription = stepStyles$StepTextBasedComponentStyleContainer5;
        this.governmentIdProcessingText = stepStyles$StepTextBasedComponentStyleContainer6;
        this.staticCaptureTipsTitle = stepStyles$StepTextBasedComponentStyleContainer7;
        this.staticCaptureTipsSubtext = stepStyles$StepTextBasedComponentStyleContainer8;
    }

    public /* synthetic */ StepStyles$GovernmentIdStepTextBasedComponentStyle(StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer2, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer5, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer6, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer7, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(stepStyles$StepTextBasedComponentStyleContainer, (i2 & 2) != 0 ? null : stepStyles$StepTextBasedComponentStyleContainer2, stepStyles$StepTextBasedComponentStyleContainer3, stepStyles$StepTextBasedComponentStyleContainer4, (i2 & 16) != 0 ? null : stepStyles$StepTextBasedComponentStyleContainer5, stepStyles$StepTextBasedComponentStyleContainer6, stepStyles$StepTextBasedComponentStyleContainer7, stepStyles$StepTextBasedComponentStyleContainer8);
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
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3 = this.governmentIdVerticalOption;
        if (stepStyles$StepTextBasedComponentStyleContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer3.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4 = this.governmentIdCaptureHintText;
        if (stepStyles$StepTextBasedComponentStyleContainer4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer4.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer5 = this.governmentIdCaptureDescription;
        if (stepStyles$StepTextBasedComponentStyleContainer5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer5.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer6 = this.governmentIdProcessingText;
        if (stepStyles$StepTextBasedComponentStyleContainer6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer6.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer7 = this.staticCaptureTipsTitle;
        if (stepStyles$StepTextBasedComponentStyleContainer7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer7.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer8 = this.staticCaptureTipsSubtext;
        if (stepStyles$StepTextBasedComponentStyleContainer8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer8.writeToParcel(dest, i2);
        }
    }
}
