package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepSecondaryButtonComponentStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$GovernmentIdStepSecondaryButtonComponentStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$GovernmentIdStepSecondaryButtonComponentStyle> CREATOR = new Creator();
    public final StepStyles$StepCancelButtonComponentStyleContainer base;
    public final StepStyles$StepCancelButtonComponentStyleContainer cancelDialogResume;
    public final StepStyles$StepCancelButtonComponentStyleContainer retakePhotoButton;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$GovernmentIdStepSecondaryButtonComponentStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepSecondaryButtonComponentStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$GovernmentIdStepSecondaryButtonComponentStyle(parcel.readInt() == 0 ? null : StepStyles$StepCancelButtonComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepCancelButtonComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StepStyles$StepCancelButtonComponentStyleContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepSecondaryButtonComponentStyle[] newArray(int i2) {
            return new StepStyles$GovernmentIdStepSecondaryButtonComponentStyle[i2];
        }
    }

    public StepStyles$GovernmentIdStepSecondaryButtonComponentStyle(StepStyles$StepCancelButtonComponentStyleContainer stepStyles$StepCancelButtonComponentStyleContainer, StepStyles$StepCancelButtonComponentStyleContainer stepStyles$StepCancelButtonComponentStyleContainer2, StepStyles$StepCancelButtonComponentStyleContainer stepStyles$StepCancelButtonComponentStyleContainer3) {
        this.base = stepStyles$StepCancelButtonComponentStyleContainer;
        this.cancelDialogResume = stepStyles$StepCancelButtonComponentStyleContainer2;
        this.retakePhotoButton = stepStyles$StepCancelButtonComponentStyleContainer3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StepStyles$StepCancelButtonComponentStyleContainer stepStyles$StepCancelButtonComponentStyleContainer = this.base;
        if (stepStyles$StepCancelButtonComponentStyleContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepCancelButtonComponentStyleContainer.writeToParcel(dest, i2);
        }
        StepStyles$StepCancelButtonComponentStyleContainer stepStyles$StepCancelButtonComponentStyleContainer2 = this.cancelDialogResume;
        if (stepStyles$StepCancelButtonComponentStyleContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepCancelButtonComponentStyleContainer2.writeToParcel(dest, i2);
        }
        StepStyles$StepCancelButtonComponentStyleContainer stepStyles$StepCancelButtonComponentStyleContainer3 = this.retakePhotoButton;
        if (stepStyles$StepCancelButtonComponentStyleContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepCancelButtonComponentStyleContainer3.writeToParcel(dest, i2);
        }
    }
}
