package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepPrimaryButtonComponentStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$GovernmentIdStepPrimaryButtonComponentStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$GovernmentIdStepPrimaryButtonComponentStyle> CREATOR = new Creator();
    public final StepStyles$StepSubmitButtonComponentStyleContainer base;
    public final StepStyles$StepSubmitButtonComponentStyleContainer cancelDialogClose;
    public final StepStyles$StepSubmitButtonComponentStyleContainer submitPhotoButton;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$GovernmentIdStepPrimaryButtonComponentStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepPrimaryButtonComponentStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$GovernmentIdStepPrimaryButtonComponentStyle(parcel.readInt() == 0 ? null : StepStyles$StepSubmitButtonComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StepStyles$StepSubmitButtonComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StepStyles$StepSubmitButtonComponentStyleContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepPrimaryButtonComponentStyle[] newArray(int i2) {
            return new StepStyles$GovernmentIdStepPrimaryButtonComponentStyle[i2];
        }
    }

    public StepStyles$GovernmentIdStepPrimaryButtonComponentStyle(StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer, StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer2, StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer3) {
        this.base = stepStyles$StepSubmitButtonComponentStyleContainer;
        this.cancelDialogClose = stepStyles$StepSubmitButtonComponentStyleContainer2;
        this.submitPhotoButton = stepStyles$StepSubmitButtonComponentStyleContainer3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer = this.base;
        if (stepStyles$StepSubmitButtonComponentStyleContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepSubmitButtonComponentStyleContainer.writeToParcel(dest, i2);
        }
        StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer2 = this.cancelDialogClose;
        if (stepStyles$StepSubmitButtonComponentStyleContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepSubmitButtonComponentStyleContainer2.writeToParcel(dest, i2);
        }
        StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer3 = this.submitPhotoButton;
        if (stepStyles$StepSubmitButtonComponentStyleContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepSubmitButtonComponentStyleContainer3.writeToParcel(dest, i2);
        }
    }
}
