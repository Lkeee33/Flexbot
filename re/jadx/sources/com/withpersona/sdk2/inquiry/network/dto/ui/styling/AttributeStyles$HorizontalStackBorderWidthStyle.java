package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$HorizontalStackBorderWidthStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$HorizontalStackBorderWidthStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$HorizontalStackBorderWidthStyle> CREATOR = new Creator();
    public final StyleElements.MeasurementSet base;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$HorizontalStackBorderWidthStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$HorizontalStackBorderWidthStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$HorizontalStackBorderWidthStyle(parcel.readInt() == 0 ? null : StyleElements.MeasurementSet.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$HorizontalStackBorderWidthStyle[] newArray(int i2) {
            return new AttributeStyles$HorizontalStackBorderWidthStyle[i2];
        }
    }

    public AttributeStyles$HorizontalStackBorderWidthStyle(StyleElements.MeasurementSet measurementSet) {
        this.base = measurementSet;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.MeasurementSet measurementSet = this.base;
        if (measurementSet == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurementSet.writeToParcel(dest, i2);
        }
    }
}
