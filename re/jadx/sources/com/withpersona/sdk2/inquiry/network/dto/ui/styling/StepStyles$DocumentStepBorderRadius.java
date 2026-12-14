package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepBorderRadius", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$DocumentStepBorderRadius implements Parcelable {
    public static final Parcelable.Creator<StepStyles$DocumentStepBorderRadius> CREATOR = new Creator();
    public final StyleElements.Measurement imagePreview;
    public final StyleElements.Measurement modal;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$DocumentStepBorderRadius> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$DocumentStepBorderRadius createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$DocumentStepBorderRadius(parcel.readInt() == 0 ? null : StyleElements.Measurement.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.Measurement.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$DocumentStepBorderRadius[] newArray(int i2) {
            return new StepStyles$DocumentStepBorderRadius[i2];
        }
    }

    public StepStyles$DocumentStepBorderRadius(StyleElements.Measurement measurement, StyleElements.Measurement measurement2) {
        this.modal = measurement;
        this.imagePreview = measurement2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.Measurement measurement = this.modal;
        if (measurement == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurement.writeToParcel(dest, i2);
        }
        StyleElements.Measurement measurement2 = this.imagePreview;
        if (measurement2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurement2.writeToParcel(dest, i2);
        }
    }
}
