package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$StepPaddingStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$StepPaddingStyle implements Parcelable {
    public static final Parcelable.Creator<StepStyles$StepPaddingStyle> CREATOR = new Creator();
    public final StepStyles$StepPaddingStyleContainer modal;
    public final StepStyles$StepPaddingStyleContainer screen;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$StepPaddingStyle> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepPaddingStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$StepPaddingStyle(parcel.readInt() == 0 ? null : StepStyles$StepPaddingStyleContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StepStyles$StepPaddingStyleContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$StepPaddingStyle[] newArray(int i2) {
            return new StepStyles$StepPaddingStyle[i2];
        }
    }

    public StepStyles$StepPaddingStyle(StepStyles$StepPaddingStyleContainer stepStyles$StepPaddingStyleContainer, StepStyles$StepPaddingStyleContainer stepStyles$StepPaddingStyleContainer2) {
        this.modal = stepStyles$StepPaddingStyleContainer;
        this.screen = stepStyles$StepPaddingStyleContainer2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StepStyles$StepPaddingStyleContainer stepStyles$StepPaddingStyleContainer = this.modal;
        if (stepStyles$StepPaddingStyleContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepPaddingStyleContainer.writeToParcel(dest, i2);
        }
        StepStyles$StepPaddingStyleContainer stepStyles$StepPaddingStyleContainer2 = this.screen;
        if (stepStyles$StepPaddingStyleContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stepStyles$StepPaddingStyleContainer2.writeToParcel(dest, i2);
        }
    }
}
