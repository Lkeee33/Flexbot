package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepImageLocalStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$GovernmentIdStepImageLocalStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$GovernmentIdStepImageLocalStyle> CREATOR = new Creator();
    public final StepStyles$GovernmentIdStepImageLocalStyleContainer illustration;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$GovernmentIdStepImageLocalStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepImageLocalStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$GovernmentIdStepImageLocalStyle(parcel.readInt() == 0 ? null : StepStyles$GovernmentIdStepImageLocalStyleContainer.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepImageLocalStyle[] newArray(int i2) {
            return new StepStyles$GovernmentIdStepImageLocalStyle[i2];
        }
    }

    public StepStyles$GovernmentIdStepImageLocalStyle(StepStyles$GovernmentIdStepImageLocalStyleContainer stepStyles$GovernmentIdStepImageLocalStyleContainer) {
        this.illustration = stepStyles$GovernmentIdStepImageLocalStyleContainer;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StepStyles$GovernmentIdStepImageLocalStyleContainer stepStyles$GovernmentIdStepImageLocalStyleContainer = this.illustration;
        if (stepStyles$GovernmentIdStepImageLocalStyleContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$GovernmentIdStepImageLocalStyleContainer.writeToParcel(dest, i2);
        }
    }
}
