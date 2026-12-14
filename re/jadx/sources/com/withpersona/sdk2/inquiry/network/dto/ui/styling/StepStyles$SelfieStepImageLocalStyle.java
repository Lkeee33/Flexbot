package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepImageLocalStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$SelfieStepImageLocalStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$SelfieStepImageLocalStyle> CREATOR = new Creator();
    public final StepStyles$SelfieStepImageLocalStyleContainer selfieStartIcon;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$SelfieStepImageLocalStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$SelfieStepImageLocalStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$SelfieStepImageLocalStyle(parcel.readInt() == 0 ? null : StepStyles$SelfieStepImageLocalStyleContainer.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$SelfieStepImageLocalStyle[] newArray(int i2) {
            return new StepStyles$SelfieStepImageLocalStyle[i2];
        }
    }

    public StepStyles$SelfieStepImageLocalStyle(StepStyles$SelfieStepImageLocalStyleContainer stepStyles$SelfieStepImageLocalStyleContainer) {
        this.selfieStartIcon = stepStyles$SelfieStepImageLocalStyleContainer;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StepStyles$SelfieStepImageLocalStyleContainer stepStyles$SelfieStepImageLocalStyleContainer = this.selfieStartIcon;
        if (stepStyles$SelfieStepImageLocalStyleContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$SelfieStepImageLocalStyleContainer.writeToParcel(dest, i2);
        }
    }
}
