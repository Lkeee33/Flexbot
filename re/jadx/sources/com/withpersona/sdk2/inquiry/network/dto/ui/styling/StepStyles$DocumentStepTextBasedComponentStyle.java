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
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepTextBasedComponentStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$DocumentStepTextBasedComponentStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$DocumentStepTextBasedComponentStyle> CREATOR = new Creator();
    public final StepStyles$StepTextBasedComponentStyleContainer base;
    public final StepStyles$StepTextBasedComponentStyleContainer documentProcessingText;
    public final StepStyles$StepTextBasedComponentStyleContainer imageName;
    public final StepStyles$StepTextBasedComponentStyleContainer modal;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$DocumentStepTextBasedComponentStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$DocumentStepTextBasedComponentStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$DocumentStepTextBasedComponentStyle(parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StepStyles$StepTextBasedComponentStyleContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$DocumentStepTextBasedComponentStyle[] newArray(int i2) {
            return new StepStyles$DocumentStepTextBasedComponentStyle[i2];
        }
    }

    public StepStyles$DocumentStepTextBasedComponentStyle(StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer2, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4) {
        this.base = stepStyles$StepTextBasedComponentStyleContainer;
        this.modal = stepStyles$StepTextBasedComponentStyleContainer2;
        this.documentProcessingText = stepStyles$StepTextBasedComponentStyleContainer3;
        this.imageName = stepStyles$StepTextBasedComponentStyleContainer4;
    }

    public /* synthetic */ StepStyles$DocumentStepTextBasedComponentStyle(StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer2, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3, StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(stepStyles$StepTextBasedComponentStyleContainer, (i2 & 2) != 0 ? null : stepStyles$StepTextBasedComponentStyleContainer2, stepStyles$StepTextBasedComponentStyleContainer3, stepStyles$StepTextBasedComponentStyleContainer4);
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
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer3 = this.documentProcessingText;
        if (stepStyles$StepTextBasedComponentStyleContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer3.writeToParcel(dest, i2);
        }
        StepStyles$StepTextBasedComponentStyleContainer stepStyles$StepTextBasedComponentStyleContainer4 = this.imageName;
        if (stepStyles$StepTextBasedComponentStyleContainer4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepTextBasedComponentStyleContainer4.writeToParcel(dest, i2);
        }
    }
}
