package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$StepPrimaryButtonComponentStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$StepPrimaryButtonComponentStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$StepPrimaryButtonComponentStyle> CREATOR = new Creator();
    public final StepStyles$StepSubmitButtonComponentStyleContainer base;
    public final StepStyles$StepSubmitButtonComponentStyleContainer cancelDialogClose;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$StepPrimaryButtonComponentStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepPrimaryButtonComponentStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$StepPrimaryButtonComponentStyle(parcel.readInt() == 0 ? null : StepStyles$StepSubmitButtonComponentStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StepStyles$StepSubmitButtonComponentStyleContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepPrimaryButtonComponentStyle[] newArray(int i2) {
            return new StepStyles$StepPrimaryButtonComponentStyle[i2];
        }
    }

    public StepStyles$StepPrimaryButtonComponentStyle(StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer, StepStyles$StepSubmitButtonComponentStyleContainer stepStyles$StepSubmitButtonComponentStyleContainer2) {
        this.base = stepStyles$StepSubmitButtonComponentStyleContainer;
        this.cancelDialogClose = stepStyles$StepSubmitButtonComponentStyleContainer2;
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
    }
}
