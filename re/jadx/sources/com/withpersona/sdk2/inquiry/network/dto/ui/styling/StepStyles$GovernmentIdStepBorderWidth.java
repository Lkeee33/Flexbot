package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepBorderWidth", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StepStyles$GovernmentIdStepBorderWidth implements Parcelable {
    public static final Parcelable.Creator<StepStyles$GovernmentIdStepBorderWidth> CREATOR = new Creator();
    public final StyleElements.MeasurementSet governmentIdCaptureFeedBox;
    public final StyleElements.MeasurementSet governmentIdReviewImageBox;
    public final StyleElements.MeasurementSet governmentIdSelectOption;

    /* JADX INFO: compiled from: StepStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StepStyles$GovernmentIdStepBorderWidth> {
        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepBorderWidth createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StepStyles$GovernmentIdStepBorderWidth(parcel.readInt() == 0 ? null : StyleElements.MeasurementSet.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.MeasurementSet.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.MeasurementSet.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final StepStyles$GovernmentIdStepBorderWidth[] newArray(int i2) {
            return new StepStyles$GovernmentIdStepBorderWidth[i2];
        }
    }

    public StepStyles$GovernmentIdStepBorderWidth(StyleElements.MeasurementSet measurementSet, StyleElements.MeasurementSet measurementSet2, StyleElements.MeasurementSet measurementSet3) {
        this.governmentIdSelectOption = measurementSet;
        this.governmentIdCaptureFeedBox = measurementSet2;
        this.governmentIdReviewImageBox = measurementSet3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.MeasurementSet measurementSet = this.governmentIdSelectOption;
        if (measurementSet == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurementSet.writeToParcel(dest, i2);
        }
        StyleElements.MeasurementSet measurementSet2 = this.governmentIdCaptureFeedBox;
        if (measurementSet2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurementSet2.writeToParcel(dest, i2);
        }
        StyleElements.MeasurementSet measurementSet3 = this.governmentIdReviewImageBox;
        if (measurementSet3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurementSet3.writeToParcel(dest, i2);
        }
    }
}
